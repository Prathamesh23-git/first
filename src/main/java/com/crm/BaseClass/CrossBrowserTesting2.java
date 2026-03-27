package com.crm.BaseClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CrossBrowserTesting2 {
	
	
	
	public static void main(String[] args) throws InterruptedException {
		
	 WebDriver driver = null;
		 String browser="chrome";
		 
		if(browser.equalsIgnoreCase("chrome")) {
			
			driver = new ChromeDriver(); 
			
			}
		else if(browser.equalsIgnoreCase("edge")) {
			
			
			driver = new EdgeDriver();
			
		}
		
		else if(browser.equalsIgnoreCase("fiRefox")) {
			
			
			driver = new FirefoxDriver();
			
		}
		
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
		
		
		
		
		
	}


}
