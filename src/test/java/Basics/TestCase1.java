package Basics;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestCase1 {
	
	@Test
	public void main() throws InterruptedException {
		
		WebDriver d = new ChromeDriver();
		
		d.manage().window().maximize();
		
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		d.findElement(By.name("username")).sendKeys("Admin");
		
		Thread.sleep(1000);
		
		d.findElement(By.name("password")).sendKeys("admin123");
		
		Thread.sleep(1000);
		
		d.findElement(By.xpath("//button[@type='submit']")).click();
		
		WebElement applyLeaveButton =d.findElement(By.xpath("//button[@title='Apply Leave']"));
		
		if(applyLeaveButton.isEnabled()) {
			
			applyLeaveButton.click();
		}
		
		else
		{
			d.close();
			fail("apply leave button is disable and that is defect");
		}
		
		d.close();
		
	}
	

}
