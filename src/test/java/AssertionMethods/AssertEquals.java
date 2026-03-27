package AssertionMethods;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AssertEquals {
	@Test
	public void main() {
		
		String expectedUrl="https://demowebshop.tricentis.com/";
		WebDriver  driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demowebshop.tricentis.com/");
		
		
		String acctualUrl =driver.getCurrentUrl();
		
	   assertEquals(expectedUrl,acctualUrl);
	   
	   System.out.println("You are in Demo web shop");
		
		
	}

}
