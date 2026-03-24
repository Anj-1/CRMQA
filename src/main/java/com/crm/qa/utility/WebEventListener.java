package com.crm.qa.utility;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.events.WebDriverListener;

import com.crm.qa.base.TestBase;

public class WebEventListener extends TestBase implements WebDriverListener {
	
	@Override
    public void beforeClick(WebElement element) {
        System.out.println("Trying to click on: " + element);
    }

    @Override
    public void afterClick(WebElement element) {
        System.out.println("Clicked on: " + element);
    }

    @Override
    public void beforeFindElement(WebDriver driver, By locator) {
    	System.out.println("Trying to find element: " + locator);
    }

    @Override
    public void afterFindElement(WebDriver driver, By locator, WebElement result) {
    	System.out.println("Found element: " + locator);
    }

    @Override
    public void onError(Object target, Method method, Object[] args, InvocationTargetException e) {
        System.out.println("Exception occurred: " + e.getCause().getMessage());

        try {
            if (target instanceof WebDriver) {
                WebDriver driver = (WebDriver) target;
                TestUtilClass.captureScreenshot(driver, "Error_" + System.currentTimeMillis());
            }
        } catch (Exception ex) {
            System.out.println("Failed to capture screenshot: " + ex.getMessage());
        }
    }


}
