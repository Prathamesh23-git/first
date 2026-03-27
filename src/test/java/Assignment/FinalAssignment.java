package Assignment;

import java.time.Duration;

import javax.swing.plaf.basic.BasicInternalFrameTitlePane.MaximizeAction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class FinalAssignment {
	
	 public static ChromeDriver d ;
	
	
	@BeforeMethod
	public void login() {
		
		d=new ChromeDriver();
		
		d.manage().window().maximize();
		
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
	    d.findElement(By.name("username")).sendKeys("Admin");
	
    
    	
    	d.findElement(By.name("password")).sendKeys("admin123");
    	
    
    	
    	d.findElement(By.xpath("//button[@type='submit']")).click();
	}
	
	
	
	@Test(priority = 0)
	public void first() {
		
		WebElement element =d.findElement(By.xpath("//button[@title='Assign Leave']"));
		System.out.println(element.isEnabled());
	}
	
	@Test(priority = 1)
    public void second() {
		
		WebElement element =d.findElement(By.xpath("//button[@title='Leave List']"));
		System.out.println(element.isEnabled());
	}
    
	@Test(priority = 2)
    public void third() {
		
		WebElement element =d.findElement(By.xpath("//button[@title='Timesheets']"));
		System.out.println(element.isEnabled());
	}
	
	@Test(priority = 3)
    public void fourth() {
		
		WebElement element =d.findElement(By.xpath("//button[@title='Apply Leave']"));
		System.out.println(element.isEnabled());
	}
    
	@Test(priority = 4)
    public void fifth() {
		
		WebElement element =d.findElement(By.xpath("//button[@title='My Leave']"));
		System.out.println(element.isEnabled());
	}
    
	@Test(priority = 5)
    public void sixth() {
		
		WebElement element =d.findElement(By.xpath("//button[@title='My Timesheet']"));
		System.out.println(element.isEnabled());
	}
	@AfterMethod
	
	public void postCondition() throws InterruptedException {
		d.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
		Thread.sleep(2000);
		d.findElement(By.xpath("//a[text()='Logout']")).click();
		d.close();
	}
	

}
