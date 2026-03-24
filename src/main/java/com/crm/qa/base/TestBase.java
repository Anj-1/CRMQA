package com.crm.qa.base;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;

import com.crm.qa.utility.TestUtilClass;
import com.crm.qa.utility.WebEventListener;

public class TestBase {
	public static WebDriver driver;
	public static Properties prop;
	public static WebEventListener eventListener;

	public TestBase() {
		try {
			prop = new Properties();
			FileInputStream ip = new FileInputStream(
					"C:/Users/beatb/eclipse-workspace/FreeCRM/src/main/java/com/crm/qa/config/config.properties");
			prop.load(ip);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	//Browser Initialization
	public static void initialization() {
		String browserName = prop.getProperty("browser");
		WebDriver rawDriver = null;

		if (browserName.equalsIgnoreCase("chrome")) {
			String cd = prop.getProperty("chromeDriverPath");
			System.setProperty("webdriver.chrome.driver", cd);


			rawDriver = new ChromeDriver();
		} else if (browserName.equalsIgnoreCase("FF")) {
			String ff= prop.getProperty("firefoxDriverPath");
			System.setProperty("webdriver.gecko.driver", ff);

			rawDriver = new FirefoxDriver();
		}
		// Create listener (must implement WebDriverListener in Selenium 4)
		eventListener = new WebEventListener();

		// Wrap raw driver with EventFiringDecorator
		driver = new EventFiringDecorator<>(eventListener).decorate(rawDriver);

		// Standard driver setup
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestUtilClass.Page_Load_Timeout));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TestUtilClass.Implicitly_wait));
        driver.get(prop.getProperty("url"));
	}


}


