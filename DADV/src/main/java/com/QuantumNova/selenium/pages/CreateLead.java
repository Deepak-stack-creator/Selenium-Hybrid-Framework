package com.QuantumNova.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.QuantumNova.selenium.api.base.ProjectSpecificMethod;

import io.cucumber.java.en.When;

public class CreateLead extends ProjectSpecificMethod {
	
  
	@When("user enters the company name as {string}")
	public CreateLead user_enters_the_company_name_as_testleaf(String cname) {
		getrDriver().findElement(By.id("createLeadForm_companyName")).sendKeys(cname);
		return this;
	}

	@When("user enters the first name as (.*)$")
	public CreateLead user_enters_the_first_name_as_bhuvanesh(String fname) {
		getrDriver().findElement(By.id("createLeadForm_firstName")).sendKeys(fname);
		return this;
	}
	

	@When("user enters the last name as (.*)$")
	public CreateLead user_enters_the_last_name_as_m(String lname) {
		getrDriver().findElement(By.id("createLeadForm_lastName")).sendKeys(lname);
		return this;
	}
	

	@When("user enters the phone number as (.*)$")
	public CreateLead user_enters_the_phone_number(String phNo) {
		getrDriver().findElement(By.id("createLeadForm_primaryPhoneNumber")).sendKeys(phNo);
		return this;
	}
	
	
	//io.cucumber.core.runner.DuplicateStepDefinitionException
	@When("user clicks the create lead submit button")
	public ViewLeadspage user_clicks_the_create_lead_submit_button() {
		getrDriver().findElement(By.name("submitButton")).click();
		
		return new ViewLeadspage();
		
		
	}


	
	}


