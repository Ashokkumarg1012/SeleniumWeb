package org.web.flipkartTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	WebDriver driver;
	String dd;
	private static ThreadLocal<WebDriver> tdriver = new ThreadLocal<>();
	public void setDriver(WebDriver driver)
	{
		tdriver.set(driver);;
	}
	public WebDriver getDriver()
	{
		return tdriver.get();
	}
	
	@Parameters("browser")
	@BeforeTest

	public void setup(String browser) throws IOException {
		
		
		
		
		if(browser.equalsIgnoreCase("chrome"))
		{
			driver = WebDriverManager.chromedriver().create();
			setDriver(driver);
		}
		else if(browser.equalsIgnoreCase("edge"))
		{
			driver = WebDriverManager.edgedriver().create();
			setDriver(driver);
		}
		
		Properties prop = new Properties();
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"//Resources//config.properties");
		prop.load(file);
		dd = prop.getProperty("dropdown");
		
		getDriver().get("https://testautomationpractice.blogspot.com/");
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	
	public void scrollToView(WebElement ele)
	{
		((JavascriptExecutor)getDriver()).executeScript("arguments[0].scrollIntoView(true);", ele);
	}

	@AfterClass

	public void teardown() {
		getDriver().quit();
		tdriver.remove();
	}

}
