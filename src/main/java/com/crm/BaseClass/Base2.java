package com.crm.BaseClass;

import org.checkerframework.checker.units.qual.min;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class Base2 {

			public static ChromeDriver  driver = null;
			
			@BeforeClass
			public static void preCondition() {
				
				driver = new ChromeDriver();
				driver.manage().window().maximize();
				driver.navigate().to("https://demowebshop.tricentis.com/");
			}
			
			@BeforeMethod
			public static void login() {
				driver.findElement(By.className("ico-login")).click();
				driver.findElement(By.id("Email")).sendKeys("pratham905@gmail.com");
				driver.findElement(By.name("Password")).sendKeys("pratham@1234");
				driver.findElement(By.cssSelector(".button-1.login-button")).click();
			}
			@AfterMethod
			public static void logout() {
				driver.findElement(By.linkText("Log out")).click();
				
			}
			@AfterClass
			public static void postCondition() {
				driver.close();
			}
			
	


	}

