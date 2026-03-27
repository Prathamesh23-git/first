package com.crm.BaseClass;

import static org.testng.Assert.fail;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

import com.crm.pom.DashBoard;
import com.crm.pom.Login;

public class BaseClassOrangeHRM {
	
	 public  static WebDriver d = null;
	 
       String browser;
       String url;
       String username ;
       String password;
       
	  @BeforeClass
	 public  void preCondition() throws IOException {
		 Properties p = new Properties();
		 
		 FileInputStream fis = new FileInputStream("./src/main/resources/OrangeHRM.properties");
		 
		 p.load(fis);
		 
		  browser = p.getProperty("browser");
		  url = p.getProperty("url");
		  username=p.getProperty("username");
		  password = p.getProperty("password");
		 
		 
		if(browser.equalsIgnoreCase("chrome")) {
			
			d = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			
			d = new EdgeDriver();
		}
		else if(browser.equalsIgnoreCase("Firefox")) {
			
			d= new FirefoxDriver();
		}
		 
        d.manage().window().maximize();
        d.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		d.get(url);
		 
	 }
	 
	@BeforeMethod
	   public void  login() {
		 
		 Login l = new Login(d);
	
		 l.username().sendKeys(username);
		 l.password().sendKeys(password);
		 l.button().click();
		
	  }
	@AfterMethod 
	public void postCondition() throws InterruptedException {
		
		d.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
		Thread.sleep(2000);
		d.findElement(By.xpath("(//a[@role='menuitem'])[4]")).click();
		d.close();
    }

}
