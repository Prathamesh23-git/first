package AssertionMethods;

import static org.testng.Assert.assertTrue;
import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Fail {
	@Test
public void main() {
		
		
		WebDriver  driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		fail();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement button=driver.findElement(By.id("pollanswers-1")); 
	
		
		
		System.out.println("You are in demowebshop and button is Slected");

      }

}
