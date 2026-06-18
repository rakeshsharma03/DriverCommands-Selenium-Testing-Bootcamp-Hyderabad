package com.TitleAndLoginHIOX.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TitleAndSource 
{
	WebDriver driver;
	
	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();
		driver.navigate().to("https://www.login.hiox.com/register?referrer=easycalculation.com");
		driver.manage().window().maximize();

	}
	
	@Test
	public void locatorsID() {
		
		String title = driver.getTitle();
		System.out.println("Page Title: " + title);
		String page = driver.getPageSource();
		System.out.println(page);
		String pageSource = driver.getPageSource();
		System.out.println("Page Source Length: " + pageSource.length());

	}
	
	@AfterTest
	public void tearDown() 
	{
		driver.quit();
	}
}
