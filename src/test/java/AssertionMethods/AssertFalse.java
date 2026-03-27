package AssertionMethods;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AssertFalse {
	@Test
public void main() {
		
		
		WebDriver  driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demowebshop.tricentis.com/");
		WebElement button=driver.findElement(By.id("pollanswers-1")); 
		button.click();
		
		assertFalse(button.isSelected(),"button is Selected thats why it not executing next steps");
		
		System.out.println("You are in demowebshop and button is Slected");

}
}
