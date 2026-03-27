package AssertionMethods;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AssertNotEquals {

	   @Test
      public void main() {
		
		String expectedUrl="https://demowebshop.tricentis./";
		WebDriver  driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demowebshop.tricentis.com/");
		
		
	   String acctualUrl =driver.getCurrentUrl();
		
	   assertNotEquals(expectedUrl, acctualUrl);
	   
	   System.out.println("You are in Demo web shop");
		
		
	}

}
