package com.AutomationPracticeLinkSource.Test;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AutomPracLinkSource 
{
	WebDriver driver;
	int totalLinks = 0;
	
	@BeforeTest
	public void setup() 
	{
		driver = new ChromeDriver();
		driver.navigate().to("http://automationpractice.com/index.php");
		driver.manage().window().maximize();
	}
	
	
	@Test
	public void TitleSourceUrl() 
	{
		String title = driver.getTitle();
		System.out.println("Page Title: " + title);
		System.out.println("Page Title Length" + title.length());
		
		String page = driver.getPageSource();
		System.out.println(page);
		String pageSource = driver.getPageSource();
		System.out.println("Page Source Length: " + pageSource.length());
		
		List<WebElement> links=driver.findElements(By.xpath("//a"));
		int linkcount=links.size();
		totalLinks= totalLinks + links.size();
		
		 System.out.println("Number of links: "+linkcount);
		 for(WebElement link:links) 
		 {
			System.out.println(link.getAttribute("href"));
		 }
		 
		 
		 String url = driver.getCurrentUrl();
		 String expectedUrl="http://automationpractice.com/index.php";
			if(url.equals(expectedUrl)) 
			{
				System.out.println("Test passed");
			}
			else 
			{
				System.out.println("Test failed");
			}
	}
	
	@AfterTest
	public void tearDown() 
	{
		driver.quit();
	}
}
