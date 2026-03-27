package OrangeHRM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.pom.Login;

public class LoginModule {
	@Test
	public void login() throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		Login log = new Login(driver);
		
		log.username().sendKeys("Admin");
		Thread.sleep(2000);
		
		log.password().sendKeys("admin123");
		Thread.sleep(2000);
		
		log.button().click();
		
	}

}
