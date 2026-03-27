package HelperMethods;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class EnableMethod {
	
	
    @Test(enabled = false)
	
	public void csk() {
		
		WebDriver d = new ChromeDriver();
		
		d.manage().window().maximize();
		
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		d.get("https://www.chennaisuperkings.com/");
		
		d.close();
		
	}
	
	  @Test()
       public void mi() {
		
		WebDriver d = new ChromeDriver();
		
		d.manage().window().maximize();
		
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		d.get("https://www.mumbaiindians.com/");
		
		d.close();
		
	}
       
       @Test()
       public void rcb() {
   		
   		WebDriver d = new ChromeDriver();
   		
   		d.manage().window().maximize();
   		
   		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
   		
   		d.get("https://www.royalchallengers.com/");
   		
   		d.close();
   		
   	}

}
