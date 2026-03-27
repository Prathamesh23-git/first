package Basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestNGMainMethod {
	
    @Test
	public void main() {
    	
    	System.out.println("hello");
    	
    	WebDriver d = new ChromeDriver();
		
	}

}
