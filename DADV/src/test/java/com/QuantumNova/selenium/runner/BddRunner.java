package com.QuantumNova.selenium.runner;


import org.testng.annotations.DataProvider;

import com.QuantumNova.selenium.api.base.ProjectSpecificMethod;

import io.cucumber.testng.CucumberOptions;

	@CucumberOptions(features = "src/main/java/com/QuantumNova/selenium/features",
    glue = {"com.QuantumNova.selenium.pages"},
	dryRun = false,
	publish = true,
	monochrome = true,
	tags = "@positive or @negative")
	
	public class BddRunner extends ProjectSpecificMethod {

		    @DataProvider(parallel = true)
		    public Object[][] scenarios() {
		        return super.scenarios();
		    }

	}