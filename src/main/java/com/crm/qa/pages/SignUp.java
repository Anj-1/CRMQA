package com.crm.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.qa.base.TestBase;



public class SignUp extends TestBase {
	
	// Locator for the "Sign Up" button
	@FindBy(xpath="//a[contains(text(),'Sign Up')]")
	WebElement signupBtn;
	
	// Locator for the "Log in here" link on the sign up page
	@FindBy(xpath= "//a[contains(text(), 'Got an account? Log in here')]")
	WebElement signUpLogin;
	
	// Locator for the email input text field
	@FindBy(xpath="//input[contains(@name,'email')]")
	WebElement emailtextfield;
	
	// Locator for the Password text field
	@FindBy(xpath="//input[contains(@name,'password')]")
	WebElement pwdtextfield;
	
	// Locator for "login" button on the sign up page
	@FindBy(xpath="//div[contains(text(),'Login')]")
	WebElement loginSignUpBtn;

	// Constructor to initialize PageFactory elements
	public SignUp() {
		PageFactory.initElements(driver, this);

	}
	// Actions
	// Clicks on the "Sign Up" button
	public void register() {
		signupBtn.click();
	}
	
	// Returns the title of the Sign Up page
	public String validateSignUppageTitle() {
		return driver.getTitle();
	}
	
	// Clicks on the "Log in here" link
	public void signUpLogin() {
		signUpLogin.click();
	}
	//Redirect to home page after successful login. valid credentials
	public Homepage login(String email ,String pwd) {
		emailtextfield.sendKeys(email);
		pwdtextfield.sendKeys(pwd);
		loginSignUpBtn.click();

		return new Homepage();
	}

}
