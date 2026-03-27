package GroupExecution;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Rcb {
	@Test(groups = "Integration")
	public void rcb() {
		
       WebDriver d = new ChromeDriver();
   		
   		d.manage().window().maximize();
   		
   		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
   		
   		d.get("https://www.royalchallengers.com/");
   		
   		d.close();
	}

}
