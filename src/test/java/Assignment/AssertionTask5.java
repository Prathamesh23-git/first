package Assignment;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

public class AssertionTask5 extends BaseClass {
	
	@Test
	public void ecomLinks() throws InterruptedException {
		
		preCondition("https://demowebshop.tricentis.com/");
		
		login();
		
		
        Actions a = new Actions(driver);
		
		a.keyDown(Keys.PAGE_DOWN).perform();
		
		a.keyDown(Keys.PAGE_DOWN).perform();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='Facebook']")).click();
    	
    	Thread.sleep(2000);
    	
    	driver.findElement(By.xpath("//a[text()='Twitter']")).click();
    	
        Thread.sleep(2000);
    	
    	driver.findElement(By.xpath("//a[text()='YouTube']")).click();
    	
        Thread.sleep(2000);
    	
    	driver.findElement(By.xpath("//a[text()='Google+']")).click();
    	
    	
    	String parent=driver.getWindowHandle();
    	
    	Set<String> allChild=driver.getWindowHandles();
    	
    	allChild.remove(parent);
    	
    	Assertion as = new Assertion();
    	
    	
    	for(String s :allChild) {
    		
    		as.assertEquals(s, parent,"not equals");
    		
    		driver.switchTo().window(s);
    		
    		System.out.println(driver.getCurrentUrl());
    	}
    	
    	logout();
    	postCondition();
	}

}
