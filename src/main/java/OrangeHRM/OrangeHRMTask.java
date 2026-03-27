package OrangeHRM;

import java.awt.AWTException;
import java.awt.Desktop.Action;
import java.awt.Robot;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

import com.crm.BaseClass.BaseClassOrangeHRM;
import com.crm.pom.Admin;

public class OrangeHRMTask extends BaseClassOrangeHRM{
	
	static Random r = new Random();
	 static int  mid = r.nextInt(1000);
	 static  String name = "alex"+mid+"jhon";
	
	@Test
	public void searchUser() throws IOException, InterruptedException, AWTException {
		
		Thread.sleep(3000);
		//preCondition();
		//login();
		
		Admin a = new Admin(d);
		a.admin().click();
		a.addButton().click();
		
		Thread.sleep(2000);
		
		d.findElement(By.xpath("(//div[text()='-- Select --'])[1]")).click();
		
		Actions ac = new Actions(d);
		ac.keyDown(Keys.ARROW_DOWN).perform();
		Thread.sleep(2000);
		ac.keyDown(Keys.ENTER).perform();
		
		Thread.sleep(4000);
		
		d.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("p");
		
		Thread.sleep(10000);
		
		ac.keyDown(Keys.ARROW_DOWN).perform();
		Thread.sleep(2000);
		ac.keyDown(Keys.ENTER).perform();
		
		Thread.sleep(2000);
		
		d.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[2]")).click();
		
		ac.keyDown(Keys.ARROW_DOWN).perform();
		Thread.sleep(2000);
		ac.keyDown(Keys.ENTER).perform();
		
		Thread.sleep(2000);
		
		d.findElement(By.xpath("//label[text()='Username']/../following-sibling::div/input")).sendKeys(name);
		
		Thread.sleep(2000);
		
		d.findElement(By.xpath("//label[text()='Password']/../following-sibling::div/input")).sendKeys("pratha@6547");
		
		
		Thread.sleep(2000);
		
		d.findElement(By.xpath("//label[text()='Confirm Password']/../following-sibling::div/input")).sendKeys("pratha@6547");
		
		Thread.sleep(2000);
		
		d.findElement(By.xpath("//button[text()=' Save ']")).click();
		
		Thread.sleep(20000);
		
		
		d.findElement(By.xpath("//label[text()='Username']/../following-sibling::div/input"))
		      .sendKeys(name);

		d.findElement(By.xpath("//button[@type='submit']")).click();

		WebElement userRow = d.findElement(By.xpath("(//div[@role='row'])[2]"));
		
		Thread.sleep(3000);
		Assertion as = new Assertion();
		as.assertTrue(userRow.getText().contains(name),"user is not created");
		
		String s ="(1) Record Found";
	String text  =	d.findElement(By.xpath("//div[@class='oxd-table-card']")).getText();
	System.out.println(text);
	
	Thread.sleep(3000);
	String result=d.findElement(By.xpath("//button[text()=' Add ']/../following-sibling::div/hr/following-sibling::div/span")).getText();
	
	System.out.println(result);
	
	if(s.equals(result)) {
		System.out.println("user found");
	}
	
	else {
		System.out.println("user not found");
	}
	
   postCondition();
//		WebDriverWait wait = new WebDriverWait(d,Duration.ofSeconds(30));
//		
//		wait.until(ExpectedConditions.element)
		
		//WebElement element= d.findElement(By.xpath("//label[text()='Employee Name']/../following-sibling::div"));
		
//		element.sendKeys("p");
//		
//		Thread.sleep(2000);
//
//		
//		d.findElement(By.xpath("//label[text()='Employee Name']/../following-sibling::div")).sendKeys("p");
//		
//		Thread.sleep(5000);
		
//		ac.keyDown(Keys.ARROW_DOWN).perform();
//		Thread.sleep(2000);
//		ac.keyDown(Keys.ENTER);
		
		
		
		
		
	}
	

}  
