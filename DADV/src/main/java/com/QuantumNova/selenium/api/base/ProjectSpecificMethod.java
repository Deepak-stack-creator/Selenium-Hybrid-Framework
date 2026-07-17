package com.QuantumNova.selenium.api.base;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

import com.QuantumNova.selenium.utils.DataLibrary;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.beust.jcommander.Parameter;

import io.cucumber.testng.AbstractTestNGCucumberTests;

public class ProjectSpecificMethod extends AbstractTestNGCucumberTests{
	
	//public RemoteWebDriver driver;
	public static final ThreadLocal<RemoteWebDriver> rDriver = new ThreadLocal<RemoteWebDriver>();
	public static String filePath,testname,testDescription,testAuthor,testCategory;
	public static ExtentReports extent;
	public static ExtentTest test;	

	@Parameters({"browserName","url"})
	@BeforeMethod
	public void preCondition(String browserName,String url ) {
				
		switch (browserName.toLowerCase()) {
		case "firefox":
				setrDriver(new FirefoxDriver());	
			break;
			
		default :
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--guest");
		setrDriver(new ChromeDriver(options));
			break;
		}
		getrDriver().manage().window().maximize();
		getrDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		getrDriver().get(url);
		System.out.println("From base:"+getrDriver());
	}
	
	
	@AfterMethod
	public void postCondition() {

		getrDriver().quit();
	}
	
	@DataProvider(name = "fetchdata")
	public  String[][] sendData() throws IOException {
		return DataLibrary.readData(filePath);
	}


	public void setrDriver(RemoteWebDriver driver) {
		rDriver.set(driver);
	}
	
	public RemoteWebDriver getrDriver() {
		
		return rDriver.get();
	}


//==================================Extent Report Implementation===============================//
	@BeforeSuite
	public void startReport() {
		
		LocalDateTime currentdateandTime = LocalDateTime.now();
		DateTimeFormatter expectedpattern = DateTimeFormatter.ofPattern("yyyy-MM-dd,EEE HH_mm_ss a");
		String timestamp = currentdateandTime.format(expectedpattern);
		ExtentSparkReporter spark = new ExtentSparkReporter("./reports/"+timestamp+"result.html");
	    extent = new ExtentReports();
		extent.attachReporter(spark);
	
	}
    @AfterSuite
	public void stopReport() {
		extent.flush();		
		System.out.println("Reported Generated Successfully");		
	}
	
    @BeforeClass
	public void testCaseDeatils() {
	   test = extent.createTest(testname, testDescription);
		test.assignAuthor(testAuthor);
		test.assignCategory(testCategory);
	
	}
	
    public int takesnap()  throws IOException {
    	int ranNum =(int) (Math.random()*999999);
    	File source = getrDriver().getScreenshotAs(OutputType.FILE);
		File destination = new File("./snap/"+ranNum+".png");
		FileUtils.copyFile(source, destination);
		return ranNum;
}
    public void reportStep(String status, String message) throws IOException {
    	
    	int ranNum = takesnap() ;
    	if (status.equalsIgnoreCase("PASS")) {
    		
    		test.pass(message,MediaEntityBuilder.createScreenCaptureFromPath("./snap/"+ranNum+".png").build());
			
		} else
		
		{
			test.fail(message,MediaEntityBuilder.createScreenCaptureFromPath("./snap/"+ranNum+".png").build());

		}

	}
}
