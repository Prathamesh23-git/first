package HelperMethods;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TimeOutMethod {
	
	
@Test(timeOut = 1000)
	
	public void csk() throws InterruptedException {
		
		WebDriver d = new ChromeDriver();
		
		d.manage().window().maximize();
		
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		d.get("https://www.chennaisuperkings.com/");
		
		Thread.sleep(2000);
		d.close();
		
		
		
	}
	
	  @Test(priority = 0)
       public void mi() {
		
		WebDriver d = new ChromeDriver();
		
		d.manage().window().maximize();
		
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		d.get("https://www.mumbaiindians.com/");
		
		d.close();
		
	}
       
       @Test(priority = -1)
       public void rcb() {
   		
   		WebDriver d = new ChromeDriver();
   		
   		d.manage().window().maximize();
   		
   		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
   		
   		d.get("https://www.royalchallengers.com/");
   		
   		d.close();
   		
   	}
}
