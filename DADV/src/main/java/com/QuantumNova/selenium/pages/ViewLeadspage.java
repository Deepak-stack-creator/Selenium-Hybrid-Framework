package com.QuantumNova.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.QuantumNova.selenium.api.base.ProjectSpecificMethod;

import io.cucumber.java.en.Then;

public class ViewLeadspage extends ProjectSpecificMethod {
	
	@Then("user verify the lead id using the company name")
	public ViewLeadspage user_verify_the_lead_id_using_the_company_name() {
		String text = getrDriver().findElement(By.id("viewLead_companyName_sp")).getText();
		System.out.println(text);
		return this;
	}
	
	
	}

		
		
	
	