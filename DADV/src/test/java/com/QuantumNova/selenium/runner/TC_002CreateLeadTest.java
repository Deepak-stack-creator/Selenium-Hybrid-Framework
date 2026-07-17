package com.QuantumNova.selenium.runner;

import java.io.IOException;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.QuantumNova.selenium.api.base.ProjectSpecificMethod;
import com.QuantumNova.selenium.pages.Loginpage;

public class TC_002CreateLeadTest extends ProjectSpecificMethod {
	
	@BeforeTest
	  public void selectDataPath() {
		filePath = "CreateLead";
		testname = "Logincheck";
		testDescription = "Test to verify the application accept the valid credentials";
		testAuthor = "Deepak";
		testCategory = "Smoke";
	  }
	@Test(dataProvider ="fetchdata")

	public void runCreateLead(String uname,String pword,String cname,String fname,String lname,String phno) throws IOException {
		
		System.out.println("From runner:"+getrDriver());

		
		Loginpage user = new Loginpage();
		
	// Singleton design pattern --> constructor chaining


		user.enterUsername(uname).enterPassword(pword).clickLoginbutton()
		.user_clicks_the_crmsfa_link().user_clicks_the_leads_link().
		 user_clicks_the_create_lead_link().user_enters_the_company_name_as_testleaf(cname)
		    .user_enters_the_first_name_as_bhuvanesh(fname)
		    .user_enters_the_last_name_as_m(lname)
		    .user_enters_the_phone_number(phno)
		    .user_clicks_the_create_lead_submit_button()
		    .user_verify_the_lead_id_using_the_company_name();
	}

}
