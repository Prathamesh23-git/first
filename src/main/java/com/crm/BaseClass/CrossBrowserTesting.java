package com.crm.BaseClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CrossBrowserTesting {
	
	public static WebDriver driver = null;
	
	public static void main() throws InterruptedException {
		
		 String browser="chrome";
		 
		if(browser.equalsIgnoreCase("chrome")) {
			
			driver = new ChromeDriver(); 
			
			}
		else if(browser.equalsIgnoreCase("chrome")) {
			
			
			driver = new EdgeDriver();
			
		}
		
		else if(browser.equalsIgnoreCase("chrome")) {
			
			
			driver = new FirefoxDriver();
			
		}
		
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
		
		
		
		
		
	}

}
