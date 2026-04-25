package org.web.flipkartTest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SampleWeb {
	
	@Test
	public void setup() throws InterruptedException
	{
		ChromeOptions co = new ChromeOptions();
//	    co.addArguments("--headless=new");
		WebDriver driver=WebDriverManager.chromedriver().create();
//		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[@role='button']")).click();
		driver.findElement(By.xpath("//div[text()='Electronics']")).click();
		
		
		WebElement ele = driver.findElement(By.xpath("//div[contains(@id,'product')]//ancestor::div[contains(@class,'SP')])[2]"));
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();",ele);
		List<WebElement> list = driver.findElements(By.xpath("(//div[contains(@id,'product')]//ancestor::div[contains(@class,'SP')])[2]//descendant::picture"));	
		for(WebElement i:list)
		{
			System.out.println(i.getDomAttribute("src"));
		}
		
		
	}

}
