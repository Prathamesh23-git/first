package HelperMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DataProviderMethod {
	
	@org.testng.annotations.DataProvider(name="demoLogin")
	public Object[][] sender() {
		
		Object [][] obj = new Object[3][2];
		
		obj[0][0]="Prathamesh1@gmail.com";
		obj[0][1]="Prathamesh";
		obj[1][0]="Raju1@gmail.com";
		obj[1][1]="Raju";
		obj[2][0]="mintu@gmail.com";
		obj[2][1]="mintu";
		
		return obj;
	}
	
	@Test(dataProvider = "demoLogin")
	public void reciever(String username,String password) throws InterruptedException {
		
		WebDriver d = new ChromeDriver();
		
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		d.get("https://demowebshop.tricentis.com/");
		d.findElement(By.className("ico-login")).click();
		d.findElement(By.id("Email")).sendKeys(username);
		d.findElement(By.name("Password")).sendKeys(password);
		d.findElement(By.cssSelector(".button-1.login-button")).click();
		Thread.sleep(3000);
		d.close();
		
	}

}
