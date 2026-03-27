package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
	
	public static ChromeDriver  driver = null;
	
	public static void preCondition(String s) {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to(s);
	}
	
	public static void login() {
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("pratham905@gmail.com");
		driver.findElement(By.name("Password")).sendKeys("pratham@1234");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
	}
	
	public static void logout() {
		driver.findElement(By.linkText("Log out")).click();
		
	}
	
	public static void postCondition() {
		driver.close();
	}
	
}
