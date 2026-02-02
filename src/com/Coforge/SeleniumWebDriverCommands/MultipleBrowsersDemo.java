package com.Coforge.SeleniumWebDriverCommands;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class MultipleBrowsersDemo {
	WebDriver driver;
	String ChromeBaseURL="https://www.selenium.dev/downloads/";
	String FirefoxBaseURL="https://www.hollandandbarrett.com/";
	String EdgeBaseURL="https://testng.org/";
	@Test(priority=2)
	public void ChromeBrowserTest() {
		System.out.println("***Google Chrome Browser Test***");
		driver = new ChromeDriver();
		driver.get(ChromeBaseURL);
		driver.manage().window().maximize();
		
		String expectedTitle="Downloads | Selenium";
		String actualTitle=driver.getTitle();
		String url=driver.getCurrentUrl();
		int length=url.length();
		System.out.println("Current Title: "+actualTitle);
		System.out.println("Current URL: "+url);
		System.out.println("Current URL length: "+length);
		if(actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched: Test script passed.....");
		}else {
			System.out.println("Title not matched. Test Script Failed");
		}
		
		String actualURL=url;
		String expectedURL=driver.getCurrentUrl();
		driver.navigate().refresh();
		if(actualURL.equals(expectedURL)) {
			System.out.println("URL matched: Test script passed.....");
		}else {
			System.out.println("URL not matched. Test Script Failed");
		}
		driver.quit();
		System.out.println("=========================================================");
	}
	
	
	
	
	@Test(priority=1)
	public void FirefoxBrowserTest() {
		System.out.println("***Firefox Browser Test***");
		driver=new FirefoxDriver();
		driver.get(FirefoxBaseURL);
		driver.manage().window().maximize();
		
		String expectedTitle="Holland & Barrett - The UK's Leading Health & Wellness Store";
		String actualTitle=driver.getTitle();
		String url=driver.getCurrentUrl();
		int length=url.length();
		System.out.println("Current Title: "+actualTitle);
		System.out.println("Current URL: "+url);
		System.out.println("Current URL length: "+length);
		if(actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched: Test script passed.....");
		}else {
			System.out.println("Title mismatched: Test script failed.....");
		}
		String actualURL=url;
		String expectedURL=driver.getCurrentUrl();
		driver.navigate().refresh();
		if(actualURL.equals(expectedURL)) {
			System.out.println("URL matched: Test script passed.....");
		}else {
			System.out.println("URL not matched. Test Script Failed");
		}
		driver.quit();
		System.out.println("=========================================================");
	}
	
	
	
	
	
	@Test(priority=0)
	public void EdgeBrowserTest() {
		System.out.println("***Microsoft Edge Browser Test***");
		driver = new EdgeDriver();
		driver.get(EdgeBaseURL);
		driver.manage().window().maximize();
		
		String expectedTitle="TestNG Documentation";
		String actualTitle=driver.getTitle();
		String url=driver.getCurrentUrl();
		int length=url.length();
		System.out.println("Current Title: "+actualTitle);
		System.out.println("Current URL: "+url);
		System.out.println("Current URL length: "+length);
		if(actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched: Test script passed.....");
		}else {
			System.out.println("Title mismatched: Test script failed.....");
		}


		String actualURL=url;
		String expectedURL=driver.getCurrentUrl();
		driver.navigate().refresh();
		if(actualURL.equals(expectedURL)) {
			System.out.println("URL matched: Test script passed.....");
		}else {
			System.out.println("URL not matched. Test Script Failed");
		}
		driver.quit();
		System.out.println("=========================================================");
	}
	
}
