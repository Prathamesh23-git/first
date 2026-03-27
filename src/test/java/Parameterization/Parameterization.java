package Parameterization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterization {
	
	public static  WebDriver driver;
 @Parameters({"browser","url","email","password"})
	
	@Test
	public void parameterization(String browsers,String url,String email, String password) {
	
	
	if(browsers.equalsIgnoreCase(browsers)) {
		
		driver = new  ChromeDriver();
	}
	
	else if (browsers.equalsIgnoreCase(browsers)) {
		
		driver = new EdgeDriver();
	}
    else if (browsers.equalsIgnoreCase(browsers)) {
		
		driver = new FirefoxDriver();
	}
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get(url);
	driver.findElement(By.className("ico-login")).click();
	driver.findElement(By.id("Email")).sendKeys(email);
	driver.findElement(By.name("Password")).sendKeys(password);
	}

}
