package Assignment;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class AssertionTask3 extends BaseClass {
	
	@Test
	public void giftCard() throws InterruptedException {
		
		preCondition("https://demowebshop.tricentis.com/");
		
		login();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		
		Thread.sleep(2000);
		
	     WebElement element=driver.findElement(By.xpath("//div[@class='product-name']"));
	
	     String text1=element.getText();
	     
	     System.out.println(text1);
		
		driver.findElement(By.xpath("//input[@id='giftcard_2_RecipientName']")).sendKeys("Prathamesh");
		
		driver.findElement(By.xpath("//input[@id='giftcard_2_RecipientEmail']")).sendKeys("pratham90@gmail.com");
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("add-to-cart-button-2")).click();
		
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		
		String text2 =driver.findElement(By.xpath("//a[@class='product-name']")).getText();
		
		System.out.println(text2);
		
		assertEquals(text1, text2,"product not added sucessfully");
		
		System.out.println("product is add to cart sucessfully");
		
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		
		driver.findElement(By.name("updatecart")).click();
		
		logout();
		
		postCondition();
		
		
	}

}
