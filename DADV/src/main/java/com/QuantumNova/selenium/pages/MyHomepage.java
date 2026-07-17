package com.QuantumNova.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.QuantumNova.selenium.api.base.ProjectSpecificMethod;

import io.cucumber.java.en.When;

public class MyHomepage extends ProjectSpecificMethod {
	
	@When("user clicks the leads link")
	public Leadspage user_clicks_the_leads_link() {
		getrDriver().findElement(By.linkText("Leads")).click();
		
		return new Leadspage();
		
	}

}
