package com.QuantumNova.selenium.pages;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.QuantumNova.selenium.api.base.ProjectSpecificMethod;
import com.aventstack.extentreports.MediaEntityBuilder;

import io.cucumber.java.en.When;

public class Loginpage extends ProjectSpecificMethod  {
	

	@When("user enters the username as {string}")
	public Loginpage enterUsername(String uname) throws IOException{
		
		System.out.println("From pages:"+getrDriver());
		try {
			getrDriver().findElement(By.id("username")).sendKeys(uname);
			
			reportStep("PASS","User name is entered succesfully");
			
		} catch (Exception e) {
			reportStep("FAIL","Login button cannot accept the click action"+ e);
		}		
		return this;

	}
	@When("user enters the password as {string}")
	public Loginpage enterPassword(String password) throws IOException {
		
		try {
			getrDriver().findElement(By.name("PASSWORD")).sendKeys(password);
			reportStep("PASS","Password entered Successfully");
		} catch (Exception e) {
			reportStep("FAIL","Password is incorrect"+ e);

		}		
		return this;
	}
	
	@When("user clicks the submit button")
	public Welcomepage clickLoginbutton() throws IOException {

		try {
			getrDriver().findElement(By.className("decorativeSubmit")).click();
			reportStep("PASS","Login button clciked successfully");
		} catch (Exception e) {
			reportStep("FAIL","Login button cannot accept the click action"+ e);

		}
		 
		 return new Welcomepage();
	}
	

}
