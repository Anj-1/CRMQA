package com.crm.qa.Testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.crm.qa.base.TestBase;
import com.crm.qa.pages.ContactsPage;
import com.crm.qa.pages.Homepage;
import com.crm.qa.pages.SignUp;
import com.crm.qa.utility.TestUtilClass;

public class ContactspageTestCase extends TestBase{
	SignUp signup;
	Homepage homepage;
	ContactsPage contactpage;
	
	String sheetName= "Contacts";
			
	
	public ContactspageTestCase() {
		super();
	}
	
	@BeforeMethod
	public void setup() {
		initialization();
		signup = new SignUp();
		homepage = new Homepage();
		contactpage = new ContactsPage();
		signup.register();
		signup.signUpLogin();
		homepage= signup.login(prop.getProperty("email"), prop.getProperty("password"));
		contactpage= homepage.clickOnContactLink();
	}
	
	@Test(priority=1)
	public void validateContactsPageLabel() {
		boolean flag= contactpage.validateContactsLabel();
		Assert.assertTrue(flag);
	}
	@Test(priority=2)
	public void selectContactsText() {
		contactpage.selectcontactsByName("Test 1");
		contactpage.selectcontactsByName("Testng SB 2");
		}
	
	@DataProvider
	public Object[][] getCRMTestData() {
		Object[][] data= TestUtilClass.getTestData(sheetName);
		return data;
	}
	
	@Test(priority=3, dataProvider="getCRMTestData")
	public void clickCreateNewContactsbtn(String firstname, String lastname, String category, String description) {
		contactpage.clickonCreatebutton();
		//contactpage.createNewContacts("Harry", "Peter", "Contact", "I am from USA.");
		contactpage.createNewContacts(firstname, lastname, category, description);
		//contactpage.validateUserNamevisible(firstname, lastname);
		
	}
	
	
	
	@AfterMethod
	public void teardown() {
		driver.quit();
	}
	

}
