package Frameworks;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderAndDDT {
	
	@DataProvider(name="demoLogin")
	public Object[][] sender() throws EncryptedDocumentException, IOException {
		
		Object obj[][] = new Object[3][2];
		
		FileInputStream file = new FileInputStream("C:\\\\Users\\\\Lenovo\\\\Downloads\\\\login_test_data.xlsx");
		
		Workbook wb = WorkbookFactory.create(file);
		
		Sheet sh = wb.getSheet("LoginData");
		
		obj[0][0]=sh.getRow(0).getCell(0).toString();
		obj[0][1]=sh.getRow(0).getCell(1).toString();
		
		obj[1][0]=sh.getRow(1).getCell(0).toString();
		obj[1][1]=sh.getRow(1).getCell(1).toString();
		
		obj[2][0]=sh.getRow(2).getCell(0).toString();
		obj[2][1]=sh.getRow(2).getCell(1).toString();
		
		
		return obj;
		
	}
	
	@Test(dataProvider = "demoLogin")
	public void reciever(String username,String password) throws InterruptedException {
		
		WebDriver d = new ChromeDriver();
		
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		d.get("https://demowebshop.tricentis.com/");
		d.findElement(By.className("ico-login")).click();
		d.findElement(By.id("Email")).sendKeys(username);
		d.findElement(By.name("Password")).sendKeys(password);
		d.findElement(By.cssSelector(".button-1.login-button")).click();
		Thread.sleep(3000);
		d.close();
		
	}

}
