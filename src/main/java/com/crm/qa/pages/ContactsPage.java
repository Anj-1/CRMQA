package com.crm.qa.pages;

import java.time.Duration;

//import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;

import org.openqa.selenium.support.ui.WebDriverWait;

import com.crm.qa.base.TestBase;

public class ContactsPage extends TestBase{

	
	@FindBy(xpath="//span[contains(text(),'Contacts')]")
	WebElement contactsLabel;
	
	@FindBy(xpath="//button[contains(text(),'Create')]")
	WebElement createbutton;
	
	@FindBy(xpath="//input[contains(@name, 'first_name')]")
	WebElement firstname;
	
	@FindBy(xpath="//input[contains(@name, 'last_name')]")
	WebElement lastname;
	
	@FindBy(xpath="//label[text()='Description']/following-sibling::textarea")
	WebElement description;
	
	@FindBy(xpath="//button[contains(@class, 'ui linkedin button')]")
	WebElement saveBtn;
	
	
	public ContactsPage() {
		PageFactory.initElements(driver, this);
	}
	
	public boolean validateContactsLabel() {
		return contactsLabel.isDisplayed();
	}
	
	public void selectcontactsByName(String name) {
		//		WebElement checkboxLabel= driver.findElement(By.xpath("//tr[td/a[text()='"+name+"']]//div[contains(@class,'checkbox')]/label"));
		//		checkboxLabel.click();
		//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//		WebElement checkboxLabel = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'"+name+"')]/parent::td/preceding-sibling::td//div[contains(@class,'checkbox')]/input")));
		//		checkboxLabel.click();
		WebElement hiddenCheckbox = driver.findElement(By.xpath("//tr[td/a[text()='"+name+"']]//input[@name='id']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", hiddenCheckbox);



	}
	public void clickonCreatebutton() {
		createbutton.click();
	}

	public void createNewContacts(String fname, String lname, String category, String desc) {
		firstname.sendKeys(fname);
		lastname.sendKeys(lname);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement categoryDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@name='category' and @role= 'listbox']")));
		categoryDropdown.click();
		WebElement selectCategoryDropdownValue = wait.until(ExpectedConditions.elementToBeClickable(
			        By.xpath("//div[@class='visible menu transition']//div[@class='item']//span[text()='"+category+"']")));
			selectCategoryDropdownValue.click();

		description.sendKeys(desc);
		saveBtn.click();

		//		Select select = new Select( driver.findElement(By.xpath("//div[@name='category']//div[contains(text(),'Select')]")));//we can't use select class of selenium as value comes in Div
		//		//Select select = new Select(driver.findElement(By.name(category)));
		//		select.selectByVisibleText(category);

	}

	public void validateUserNamevisible(String username) {
		WebElement newusernamevisible = driver.findElement(By.xpath("//span[contains(@class,'selectable') and text()='"+username+"']"));
		newusernamevisible.isDisplayed();

		
	}
}
