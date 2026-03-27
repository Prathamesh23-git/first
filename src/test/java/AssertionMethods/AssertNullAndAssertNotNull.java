package AssertionMethods;

import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AssertNullAndAssertNotNull {
	
	
	public static WebDriver driver=null;
	@Test
	public void main() {
		
		assertNull(driver,"driver reference is not null it contain somethingh");
		//assertNotNull(driver,"driver referance is null");
		
		driver=new ChromeDriver();
		
		assertNull(driver,"driver reference is not null it contain somethingh");
		//assertNotNull(driver,"driver referance is null");
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demowebshop.tricentis.com/");
		
		
		
	}

}
