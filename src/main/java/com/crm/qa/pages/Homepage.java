package com.crm.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.qa.base.TestBase;

public class Homepage extends TestBase{
	
	@FindBy(xpath="//span[contains(text(),'Anjali R')]")
	WebElement userNameLabel;
	
	@FindBy(xpath="//span[contains(text(),'Contacts')]")
	WebElement contactslink;
	
	@FindBy(xpath="//span[contains(text(),'Deals')]")
	WebElement dealLink;
	
	@FindBy(xpath="//span[contains(text(),'Tasks')]")
	WebElement taskLink;
	
	@FindBy(xpath="//span[contains(text(),'Calendar')]")
	WebElement calendarLink;
	
	public Homepage() {
		PageFactory.initElements(driver, this);
	}
	
	public String verifyHomePageTitle() {
		return driver.getTitle();
	}
	
	public boolean validateNameLabel() {
		return userNameLabel.isDisplayed();
	}
	
	public ContactsPage clickOnContactLink() {
		 contactslink.click();
		 return new ContactsPage();
	}
	
	public DealPage clickOndealLink() {
		dealLink.click();
		 return new DealPage();
	}
	
	public Taskpage clickOnTasksLink() {
		taskLink.click();
		 return new Taskpage();
	}
	public CalendarPage clickOnCalendarLink() {
		calendarLink.click();
		 return new CalendarPage();
	}

}
