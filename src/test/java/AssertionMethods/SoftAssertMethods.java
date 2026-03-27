package AssertionMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertMethods {
	
	public static WebDriver driver = null;
	@Test
	 public void main() {
		
		String expectedUrl="https://demowebshop.tricentis.";
		
		SoftAssert sf = new SoftAssert();
		
		sf.assertNull(driver,"driver reference is not null");
		
		System.out.println("it contains null");
		
	    driver=new ChromeDriver();
	    
	    sf.assertNull(driver,"driver reference is not null");
	    
	    driver.manage().window().maximize();
	    
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	    
	    driver.get("https://demowebshop.tricentis.com/");
	    
	    String acctaualURL= driver.getCurrentUrl();
	   
	    sf.assertEquals(expectedUrl,acctaualURL);
	    
	    WebElement button=driver.findElement(By.id("pollanswers-1")); 
	    
	    button.click();
	    
	    sf.assertAll();
	    
	    
	    
		
		 
	 }

}
