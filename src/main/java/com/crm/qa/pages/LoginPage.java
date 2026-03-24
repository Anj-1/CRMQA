package com.crm.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.qa.base.TestBase;

public class LoginPage extends TestBase {
	
	//Page factory 
	@FindBy(name="username")
	WebElement username;
	
	@FindBy(name="password")
	WebElement password;
	
	@FindBy(xpath="input[@value='Login']")
	WebElement loginBtn;
	
	@FindBy(xpath= "//img[contains(@class, 'img-responsive')]")
	WebElement crmLogo;
	
	//Initialization the page object
	public LoginPage() {
		PageFactory.initElements(driver, this);

}
	//Actions
	public String validateLoginpageTitle() {
		return driver.getTitle();
		
	}
	
	public boolean validateCRMImage() {
		return crmLogo.isDisplayed();
	}
	
	public Homepage login(String un ,String pwd) {
		 username.sendKeys(un);
		 password.sendKeys(pwd);
		 loginBtn.click();
		 
		 return new Homepage();
	}
}
