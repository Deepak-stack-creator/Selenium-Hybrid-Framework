package com.QuantumNova.selenium.runner;

import java.io.IOException;

import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.QuantumNova.selenium.api.base.ProjectSpecificMethod;

import com.QuantumNova.selenium.pages.Loginpage;

public class TC_001LoginTest extends ProjectSpecificMethod{
	
	@BeforeTest
	  public void selectDataPath() {
		filePath = "LoginTest";
		testname = "Logincheck";
		testDescription = "Test to verify the application accept the valid credentials";
		testAuthor = "Deepak";
		testCategory = "Smoke";
	  
	  }
	
	@Test(dataProvider ="fetchdata")
	public void runLoginTest(String uname,String pword) throws IOException {
		
		Loginpage lp = new Loginpage();
		
		lp.enterUsername(uname).enterPassword(pword).clickLoginbutton();
		
		
		
	
	}
	
	
}