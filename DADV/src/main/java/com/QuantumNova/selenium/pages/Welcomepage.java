package com.QuantumNova.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.QuantumNova.selenium.api.base.ProjectSpecificMethod;

import io.cucumber.java.en.When;


public class Welcomepage extends ProjectSpecificMethod {
	

	@When("user clicks the crmsfa link")
	public MyHomepage user_clicks_the_crmsfa_link() {
		getrDriver().findElement(By.partialLinkText("CRM/SFA")).click();
		
		return new MyHomepage();
	}


}
