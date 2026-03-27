package Listners;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.crm.Listners.Sample.class)
public class ListnerDemo {
	
	@Test(priority = 1)
	public void demo1() throws InterruptedException {
		
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		d.get("");
		Thread.sleep(2000);
		d.close();
		System.out.println("demo1");
		
	}
	
	@Test(priority = 2)
	public void demo2() throws InterruptedException {
		
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		d.get("");
		Thread.sleep(2000);
		d.close();
		System.out.println("demo1");
		
		System.out.println("demo2");
		fail();
	}
	
	@Test(dependsOnMethods = "demo2")
	public void demo3() throws InterruptedException {
		
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		d.get("");
		Thread.sleep(2000);
		d.close();
		System.out.println("demo1");
		
		System.out.println("demo3");
		
	}

}
