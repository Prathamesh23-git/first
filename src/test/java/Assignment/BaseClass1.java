package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass1 {
	
	public static ChromeDriver d = null;
	
    public static void preCondition(String s) {
		
    	d= new ChromeDriver();
    	d.manage().window().maximize();
    	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    	d.navigate().to(s);
	 
	}
    
    public static void login()  {
    	d.findElement(By.name("username")).sendKeys("Admin");
    	
    //	Thread.sleep(1000);
    	
    	d.findElement(By.name("password")).sendKeys("admin123");
    	
    //	Thread.sleep(1000);
    	
    	d.findElement(By.xpath("//button[@type='submit']")).click();
    }

}
