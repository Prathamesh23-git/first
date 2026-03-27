package Assignment;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AssertaionTask1 extends BaseClass {
	
	@Test
	public  void cummunityPoll() throws InterruptedException {
		
		preCondition("https://demowebshop.tricentis.com/");
		
		login();
		
		
   	   WebElement button1=	driver.findElement(By.id("pollanswers-1"));
	   button1.click();
	   Thread.sleep(2000);
	   assertTrue(button1.isSelected(),"button is not selected");
	   Thread.sleep(1000);
		
	   WebElement button2=driver.findElement(By.id("pollanswers-2"));
	   button2.click();
	   Thread.sleep(1000);
	   assertTrue(button2.isSelected(),"button is not selected");
		
	   WebElement button3=driver.findElement(By.id("pollanswers-3"));
	   button3.click();
	    Thread.sleep(1000);
	   assertTrue(button3.isSelected(),"button is not selected");
		
	   WebElement button4=driver.findElement(By.id("pollanswers-4"));
	   button4.click();
	   assertTrue(button4.isSelected(),"button is not selected");
	   
	   System.out.println("all buttons are  enable and clickable");
	   
	   logout();
	   
	   postCondition();

        
}

}
