package com.crm.qa.Testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.crm.qa.base.TestBase;
import com.crm.qa.pages.Homepage;
import com.crm.qa.pages.SignUp;

public class SignUpPageTestCase extends TestBase {
	SignUp signup;
	Homepage homepage;
	
	public SignUpPageTestCase() {
		super();
	}

	@BeforeMethod
	public void setup() {
		initialization();
		signup = new SignUp();
	}
	
	
	@Test(priority=1)
	public void registerPageTitleTest() {
		signup.register();
		String regPageTitle =signup.validateSignUppageTitle();
		Assert.assertEquals(regPageTitle, "Free CRM");
	}
	
	@Test(priority=2)
	public void signUptest() {
		signup.register();
		signup.signUpLogin();
		homepage= signup.login(prop.getProperty("email"), prop.getProperty("password"));
	}
	
	@AfterMethod
	public void teardown() {
		driver.quit();
	}
}
