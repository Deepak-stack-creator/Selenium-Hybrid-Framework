package com.QuantumNova.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.QuantumNova.selenium.api.base.ProjectSpecificMethod;

import io.cucumber.java.en.When;

public class Leadspage extends ProjectSpecificMethod{
	
	@When("user clicks the create lead link")
	public CreateLead user_clicks_the_create_lead_link() {
		getrDriver().findElement(By.linkText("Create Lead")).click();
		
		return new CreateLead();
	}

}
