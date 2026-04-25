package org.web.flipkartTest;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AutomationTestingPractice extends BaseTest {
	

	
	@Test(priority =0,enabled=false)
	
	public void initiate() throws IOException
	{
		
		
//		String source = driver.getPageSource();
//		System.out.println(source);
		Boolean a = driver.getPageSource().contains("404");
		Assert.assertEquals(a, true);
		
	
			WebElement element = driver.findElement(By.xpath("//h2[text()='Dynamic Web Table']"));
//			File src = element.getScreenshotAs(OutputType.FILE);
//			String de = System.getProperty("user.dir")+"//reports"+element+".png";
//			File dest = new File(de);
//			FileUtils.copyFile(src, dest);
////			FileHandler.copy(src, dest);
/// 
			
			
			
		
			
		
		}
	
	@Test(priority=2,enabled=false)
	public void paginationTest()
	{
		List<WebElement> pages = driver.findElements(By.xpath("//ul[@id='pagination']//li"));
		System.out.println("-------------------------------------");
		
			WebElement items = driver.findElement(By.xpath("(//h2[text()='Pagination Web Table']//parent::div[@data-version='1']//descendant::table[@id='productTable']//tbody//tr)[position()=1]"));
			List<WebElement> list2 = driver.findElements(By.xpath("//h2[text()='Pagination Web Table']//parent::div[@data-version='1']//descendant::table[@id='productTable']//tbody//tr"));
			for(int i=0;i<list2.size();i++)
			{
				list2.get(i).click();
				for(WebElement e:list2)
				{
					String text = e.getText();
					String[] arr = text.split(" ");
					System.out.println(arr[1]);
				}
				
				
			}
	}
	@Test(priority=1,enabled=false)
	public void dynamicTableTest()
	
	{
		WebElement ele = driver.findElement(By.xpath("//h2[text()='Dynamic Web Table']"));
		scrollToView(ele);
		
		List<WebElement> headerList = driver.findElements(By.xpath("//h2[text()='Dynamic Web Table']//parent::div[@data-version='1']//descendant::table[@id='taskTable']//thead//tr//th"));
		for(WebElement e:headerList)
		{
			System.out.println(e.getText());
		}
		
	}
	@Test(priority=3,enabled=false)
	public void uploadTest()
	{
		WebElement eleUpload = driver.findElement(By.xpath("//input[@id='singleFileInput']"));
		eleUpload.sendKeys("C://Users//sys//Desktop//abcd.pdf");
		driver.findElement(By.xpath("//button[text()=\"Upload Single File\"]")).click();
		System.out.println(driver.findElement(By.id("singleFileStatus")).getText());
	
	}
	
	@Test(priority=4,enabled=false)
	public void downloadTest()
	{
		WebElement eledownload = driver.findElement(By.xpath("//a[text()='Download Files']"));
		scrollToView(eledownload);
		driver.findElement(By.xpath("//a[text()='Download Files']")).click();
		driver.findElement(By.xpath("//textarea[@id='inputText']")).sendKeys("sample");
		driver.findElement(By.xpath("//button[text()='Generate and Download Text File']")).click();
		driver.findElement(By.xpath("//a[text()='Download Text File']")).click();
		File fileLocation = new File("C:\\Users\\sys\\AndroidStudioProjects\\Downloads");
		File[] totalFiles = fileLocation.listFiles();
		boolean fileFound = false;
		if(totalFiles!=null)
		{
			for(File file:totalFiles)
			{
				if(file.getName().equals("info.txt"))
				{
					fileFound = true;
					System.out.println("Success: file found");
					break;
				}
			}
			if(!fileFound)
			{
				System.out.println("Error: file not found");
			}
		}
		else
			System.out.println("downloads is empty");
	}
	
	@Test(priority=5,enabled=false)
	public void brokenLinks()
	{
		WebElement ele = driver.findElement(By.xpath("//div[@id='broken-links']"));
		scrollToView(ele);
		List<WebElement> links = driver.findElements(By.tagName("a"));
		for(WebElement link:links)
		{
			String url = link.getAttribute("href");
			if(url==null || url.isEmpty())
			{
				System.out.println("url is empty or null");
				continue;
			}
			try{
				
				URI uri = new URI(url);
				URL linkURL = uri.toURL();
				HttpURLConnection connection = (HttpURLConnection) linkURL.openConnection();
				connection.setRequestMethod("HEAD");
				connection.connect();
				int responseCode = connection.getResponseCode();
				
				if(responseCode>=400)
				{
					System.out.println(url+": "+responseCode);
					
				}
//				else
//					System.out.println(url+" :"+responseCode);
				
			}
			catch(Exception e)
			{
				System.out.println(url+": "+e.getMessage());
			}
		}
	}
		@Test(priority=6,enabled=false)
		public void scrollDropdown() throws InterruptedException
		{
			WebElement scroll = driver.findElement(By.xpath("//h2[text()='Scrolling DropDown']"));
			scrollToView(scroll);
			driver.findElement(By.xpath("//input[@placeholder='Select an item']")).click();
			WebElement ele = driver.findElement(By.xpath("//div[text()='"+dd+"']"));
			
			scrollToView(ele);
			String exp = ele.getText();
			ele.click();
			Thread.sleep(1000);
	//		String selected = driver.findElement(By.xpath("//input[@type='text' and @id='comboBox']//parent::div")).getText();
			
			System.out.println("Selected :"+dd);
			System.out.println("Expected :"+exp);
			Assert.assertEquals(dd, exp);
			
		}
		
		@Test(priority=7,enabled=false)
		public void dragAndDrop() throws InterruptedException
		{
			WebElement ele = driver.findElement(By.xpath("//h2[text()='Drag and Drop']"));
			scrollToView(ele);
			WebElement source = driver.findElement(By.xpath("//div[@id='draggable']"));
			WebElement dest = driver.findElement(By.xpath("//div[@id='droppable']"));
			Actions action = new Actions(driver);
//			action.dragAndDrop(source, dest).perform();
			action.clickAndHold(source).moveToElement(dest).release().build().perform();
			
			Thread.sleep(2000);
			String text = driver.findElement(By.xpath("//div[@id='droppable']//child::p")).getText();
			System.out.println(text);
			Assert.assertEquals(text, "Dropped!");
			

		}
		
		@Test(priority=8,enabled=false)
		public void doubleClick() throws InterruptedException
		{
			WebElement ele = driver.findElement(By.xpath("//button[text()='Copy Text']"));
			scrollToView(ele);
			Actions action = new Actions(driver);
			action.doubleClick(ele);
			Thread.sleep(2000);
			String text = driver.findElement(By.xpath("//input[@id='field1']")).getText();
			WebElement ele2 = driver.findElement(By.xpath("//input[@id='field1']//following-sibling::input"));
			
			System.out.println("Text"+ele2.getText());
			Assert.assertEquals(ele2.getText(), text);
			
		}
		
		@Test(priority=9,enabled=false)
		public void hover()
		{
			WebElement ele = driver.findElement(By.xpath("//button[@class='dropbtn']"));
			Actions action = new Actions(driver);
			action.moveToElement(ele).perform();
			List<WebElement> list = driver.findElements(By.xpath("//div[@class='dropdown-content']//child::a"));
			for(WebElement li:list)
			{
				System.out.println("hover item :"+li.getText());
			}
		}
		
		@Test(priority=10,enabled=false)
		public void alerts()
		{
			driver.findElement(By.xpath("//button[text()='Simple Alert']")).click();
			Alert simpleAlert = driver.switchTo().alert();
			System.out.println("Simple alert: "+simpleAlert.getText());
			simpleAlert.accept();
			
			driver.findElement(By.xpath("//button[text()='Confirmation Alert']")).click();
			Alert confirmAlert = driver.switchTo().alert();
			System.out.println("Confirm Alert: "+confirmAlert.getText());
			
			confirmAlert.dismiss();
			System.out.println(driver.findElement(By.xpath("//p[@id='demo']")).getText());
			
			driver.findElement(By.xpath("//button[text()='Prompt Alert']")).click();
			Alert promptAlert = driver.switchTo().alert();
			System.out.println("Prompt Alert: "+promptAlert.getText());
			promptAlert.sendKeys("Jaskirat");
			promptAlert.accept();
			System.out.println(driver.findElement(By.xpath("//p[@id='demo']")).getText());
			
			
		}
		
		@Test(priority=11,enabled=false)
		
		public void windowsTab()
		{
			String parent = getDriver().getWindowHandle();
			getDriver().findElement(By.xpath("//button[text()='New Tab']")).click();
			System.out.println(getDriver().getTitle());
			Set<String> tabs = getDriver().getWindowHandles();
			for(String tab:tabs)
			{
				if(!tab.equals(parent))
				{
					getDriver().switchTo().window(tab);
					System.out.println(getDriver().getTitle());
					
				}
			}
			getDriver().switchTo().newWindow(WindowType.TAB);
			Set<String> tabsNew = getDriver().getWindowHandles();
			System.out.println(getDriver().getTitle());
			for(String tab:tabsNew)
			{
				if(tab.equals(parent))
				{
					getDriver().switchTo().window(tab);
					System.out.println(getDriver().getTitle());
					
				}
			}
			getDriver().switchTo().window(parent);
			System.out.println(getDriver().getTitle());
		}
		
		@Test(enabled=false)
		public void window() throws InterruptedException
		{
			String parent = driver.getWindowHandle();
			driver.findElement(By.xpath("//button[text()='Popup Windows']")).click();
			Set<String> tabs = driver.getWindowHandles();
			for(String tab:tabs)
			{
				if(tab!=parent)
				{
					driver.switchTo().window(tab);
					System.out.println(driver.getTitle());

					
				}
			}
			driver.switchTo().window(parent);
			System.out.println(driver.getTitle());
			
		}
		
		@Test(priority=12,enabled=true)
		public void scrollMultiple()
		{
			
			getDriver().navigate().to("https://www.booksbykilo.in/new-books");
			
			Boolean found = false;
			while(!found)
			{
				List<WebElement> list = driver.findElements(By.xpath("//div[@id='productsDiv']//child::div[@class='col-lg-3 col-md-3 col-sm-6 col-xs-6']//h3"));
				
				WebElement book = driver.findElement(By.xpath("//div[@id='productsDiv']//child::div[@class='col-lg-3 col-md-3 col-sm-6 col-xs-6']//h3[text()='My First Question and Answer Book']"));
				for(WebElement li:list)
				{
					if(li.getText().equals("My First Question and Answer Book"))
					{
						System.out.println("Found the book");
						found=true;
						break;
					}
					
				}
				((JavascriptExecutor)getDriver()).executeScript("window.scrollBy(0,document.body.scrollHeight)");
				
				JavascriptExecutor js = (JavascriptExecutor)driver;
				js.executeScript("arguments[0].scrollIntoView(true);",book);
			}

		}
		
	
		
//		System.out.println(items.getText());
//		String text = items.getText();
//		String[] arr = text.split(" ");
//		System.out.println(arr[2]);
		
	
	
	

}
