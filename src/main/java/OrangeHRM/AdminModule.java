package OrangeHRM;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.crm.BaseClass.BaseClassOrangeHRM;
import com.crm.pom.Admin;

public class AdminModule extends BaseClassOrangeHRM{
	
	@Test
	public  void admin() throws InterruptedException {
		
		Admin a = new Admin(d);
		Thread.sleep(2000);
		
//		WebDriverWait wait = new WebDriverWait(d, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.elementToBeClickable(a.admin())).click();

		a.admin().click();
		
		Thread.sleep(2000);
		
		a.userManagementDrop().click();
		
		Thread.sleep(2000);
		
		a.jobDrop().click();
		
		Thread.sleep(2000);
		
		a.organization().click();
		
		Thread.sleep(2000);
		
		a.userRoleTF().click();
		
		a.employeeNameTF().sendKeys("prathamesh");
		
		
				
	}

}
