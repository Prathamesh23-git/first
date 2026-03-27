package com.crm.BaseClass;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class Script1 extends Base2 {
	
	
		
		@Test
	public void tc_001() {
		
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]"));
	}
	

                  
}