
package Listners;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.BaseClass.Base2;

@Listeners(com.crm.Listners.Screenshot.class)

public class TakeScreenshot extends Base2 {
	
	@Test(priority = 1)
	public void demo1() throws InterruptedException {
		
		
		System.out.println("demo1");
		
	}                    
	
	@Test(priority = 2)
	public void demo2() throws InterruptedException {
		
		
		
		System.out.println("demo2");
		fail();
	}
	
	@Test(dependsOnMethods = "demo2")
	public void demo3() throws InterruptedException {
		
		
		
		System.out.println("demo3");
		
	}


}
