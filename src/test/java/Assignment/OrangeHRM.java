package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class OrangeHRM extends BaseClass1{
	
	@Test
	public void main() throws InterruptedException {
		
		//d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	    preCondition("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    
	    Thread.sleep(2000);
		
	    login();
	    
	    Thread.sleep(4000);
	    
	   d.findElement(By.xpath("//button[@title='Apply Leave']")).click();
	  //  d.findElement(By.xpath("//button[@title='Assign Leave']")).click();
		
		
	}
}
