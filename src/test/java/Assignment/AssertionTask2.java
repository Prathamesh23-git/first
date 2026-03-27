package Assignment;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.List;

import javax.xml.xpath.XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class AssertionTask2 extends BaseClass {
	
	@Test
	public void addToCart() throws InterruptedException {
		
		preCondition("https://demowebshop.tricentis.com/");
		
		login();
		
		
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
		
		Thread.sleep(2000);
		
        driver.findElement(By.xpath("(//input[@class='button-2 product-box-add-to-cart-button'])[3]")).click();
		
		List<WebElement> addToCart= driver.findElements(By.xpath("//input[@class='button-2 product-box-add-to-cart-button']"));
		
		System.out.println(addToCart.size());
		for(WebElement w : addToCart) {
			
			w.click();
			Thread.sleep(3000);
			
		}
		
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		 
		 double maxPrice=0;
		 int maxIndex =0;
		
		
		List<WebElement> beforPrices = driver.findElements(By.xpath("//span[@class='product-unit-price']"));
		
		for( int i=0;i<beforPrices.size();i++ ) {
			
		  double price = Double.parseDouble(beforPrices.get(i).getText()) ;
		  
		  if(price>maxPrice) {
			  
			  maxPrice=price;
			  maxIndex=i;
			  
		  }
		  
			
			
		}
		System.out.println(maxPrice);
		System.out.println(maxIndex);
		
		List<WebElement> checkBoxes=driver.findElements(By.xpath("//input[@name='removefromcart']"));
		
		checkBoxes.get(maxIndex).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@class='button-2 update-cart-button']")).click();
		
		
		List<WebElement> afterPrices = driver.findElements(By.xpath("//span[@class='product-unit-price']"));
		
		boolean isPresnt=false;
		for(WebElement e :afterPrices) {
			
			  double price2= Double.parseDouble(e.getText());
			  
			
              if(price2==maxPrice) {
				  
				  isPresnt=true;
				  break;
			  }
		}
		
		assertTrue(!isPresnt," highest price element still exists ");
		
		System.out.println(" highest price Element get remove successfully");
		
		logout();
		
		postCondition();
	}

	
	
}
