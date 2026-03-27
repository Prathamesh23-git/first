package Frameworks;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.hssf.extractor.ExcelExtractor;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class WithoutHardCoding {
	public static WebDriver d;
	@Test
	public void  login() throws IOException {
	
		Properties p = new Properties();
		
		FileInputStream file = new FileInputStream(".\\\\src\\\\main\\\\resources\\\\Demo.properties");
		
		p.load(file);
		
		String browser=p.getProperty("browsers");
		
		String url=p.getProperty("url");
		
		String password=p.getProperty("password");
		
		String email = p.getProperty("email");
		
		String username=p.getProperty("username");
		
		
		if(browser.equalsIgnoreCase("chrome")) {
			
			d= new ChromeDriver();
		}
		
		else if(browser.equalsIgnoreCase("firefox")) {
			
			d= new FirefoxDriver();
		}
       
		else if(browser.equalsIgnoreCase("edge")) {
			
			d= new EdgeDriver();
		}
       
      else {
   	   
   	        d= new ChromeDriver();
       }
       
       d.manage().window().maximize();
       
       d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
       
       d.get(url);
       
       d.findElement(By.className("ico-login")).click();
	   d.findElement(By.id("Email")).sendKeys(email);
	   d.findElement(By.name("Password")).sendKeys(password);
	   d.findElement(By.cssSelector(".button-1.login-button")).click();
       
       
       
   
     }
}
