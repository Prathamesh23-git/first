package Assignment;

import static org.testng.Assert.assertEquals;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class AssertionTask4 extends BaseClass  {
	
	@Test
	public void allGiftCards() throws InterruptedException {
		
        preCondition("https://demowebshop.tricentis.com/");
		
		login();
		
	 driver.findElement(By.xpath("//a[contains(text(),'Gift Cards')]")).click();
	 
	 Thread.sleep(1000);
	 
       driver.findElement(By.xpath("(//input[@value='Add to cart'])[1]")).click();
	
       Thread.sleep(2000);
	
       driver.findElement(By.xpath("//input[@id='giftcard_1_RecipientName']")).sendKeys("Prathamesh");
       
       driver.findElement(By.xpath("//input[@id='giftcard_1_RecipientEmail']")).sendKeys("pratham90@gmail.com");
		
		driver.findElement(By.id("add-to-cart-button-1")).click();
		
		driver.findElement(By.xpath("//a[contains(text(),'Gift Cards')]")).click();
		
		Thread.sleep(1000);
		
		
		driver.findElement(By.xpath("(//input[@value='Add to cart'])[2]")).click();
		
	       Thread.sleep(2000);
		
	       driver.findElement(By.xpath("//input[@id='giftcard_2_RecipientName']")).sendKeys("Prathamesh");
	       
	       driver.findElement(By.xpath("//input[@id='giftcard_2_RecipientEmail']")).sendKeys("pratham90@gmail.com");
			
			driver.findElement(By.id("add-to-cart-button-2")).click();
			
			driver.findElement(By.xpath("//a[contains(text(),'Gift Cards')]")).click();
			
			Thread.sleep(1000);
			
			
			
			driver.findElement(By.xpath("(//input[@value='Add to cart'])[3]")).click();
			
		       Thread.sleep(2000);
			
		       driver.findElement(By.xpath("//input[@id='giftcard_3_RecipientName']")).sendKeys("Prathamesh");
		       
		      // driver.findElement(By.xpath("//input[@id='giftcard_3_RecipientEmail']")).sendKeys("pratham90@gmail.com");
				
				driver.findElement(By.id("add-to-cart-button-3")).click();
				
				driver.findElement(By.xpath("//a[contains(text(),'Gift Cards')]")).click();
				
				Thread.sleep(1000);
			
				
				
				driver.findElement(By.xpath("(//input[@value='Add to cart'])[4]")).click();
				
			       Thread.sleep(2000);
				
			       driver.findElement(By.xpath("//input[@id='giftcard_4_RecipientName']")).sendKeys("Prathamesh");
			       
			       //driver.findElement(By.xpath("//input[@id='giftcard_4_RecipientEmail']")).sendKeys("pratham90@gmail.com");
					
					driver.findElement(By.id("add-to-cart-button-4")).click();
					
					driver.findElement(By.xpath("//a[contains(text(),'Gift Cards')]")).click();
					
					Thread.sleep(1000);
					
					
					
					String  expectedTotal ="180.00";
					
					driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
					
					WebElement element= driver.findElement(By.xpath("//span[@class='product-price order-total']"));
				
			        System.out.println(element.getText());
			        
			       String acctualTotal= element.getText();
			       
			       assertEquals(expectedTotal,acctualTotal,"all gift card not added successfully");
			        
			      logout();
			      
			      postCondition();
			      
			      
			      
			
		
	}

}
