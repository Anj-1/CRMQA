package com.crm.qa.Testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.crm.qa.base.TestBase;
import com.crm.qa.pages.CalendarPage;
import com.crm.qa.pages.ContactsPage;
import com.crm.qa.pages.Homepage;
import com.crm.qa.pages.SignUp;
import com.crm.qa.pages.Taskpage;

public class HomePageTestCase extends TestBase{
	SignUp signup;
	Homepage homepage;
	ContactsPage contactpage;
	Taskpage taskpage;
	CalendarPage calendarpage;
	
	public HomePageTestCase() {
		super();
	}
	
	@BeforeMethod
	public void setup() {
		initialization();
		signup = new SignUp();
		homepage = new Homepage();
		contactpage = new ContactsPage();
		taskpage = new Taskpage();
		calendarpage = new CalendarPage();
		signup.register();
		signup.signUpLogin();
		homepage= signup.login(prop.getProperty("email"), prop.getProperty("password"));
	}
	
	@Test(priority=1)
	public void homePageTitleTest() {
		homepage.verifyHomePageTitle();
		String homePageTitle =homepage.verifyHomePageTitle();
		Assert.assertEquals(homePageTitle, "Free CRM", "homepage title not matched");
	}
	
	@Test(priority=2)
	public void validateUsrName() {
		boolean flag= homepage.validateNameLabel();
		Assert.assertTrue(flag);
	}
	
	@Test(priority=3)
	public void verifycontactLinkTest() {
		contactpage= homepage.clickOnContactLink();
	}
	
	@Test(priority=4)
	public void verifytaskLinkTest() {
		taskpage= homepage.clickOnTasksLink();
	}
	
	@Test(priority=5)
	public void verifycalendarLinkTest() {
		calendarpage= homepage.clickOnCalendarLink();
	}
	
	
	
	@AfterMethod
	public void teardown() {
		driver.quit();
	}

}
