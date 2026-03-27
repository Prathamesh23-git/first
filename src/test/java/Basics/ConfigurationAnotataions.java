package Basics;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ConfigurationAnotataions {
	
	@BeforeSuite
	public void beforeSuit() {
		
		System.out.println("beforeSuit method");
	}
	
	@BeforeTest
    public void beforeTest() {
		
		System.out.println("beforeTest method");
	}
	
	@BeforeClass
    public void beforeclass() {
		
		System.out.println("beforeClass method");
	}
    
	@BeforeMethod
    public void beforeMethod() {
		
		System.out.println("beforeMethod method");
	}
    
	@org.testng.annotations.Test
    public void Test1() {
    	
    	System.out.println(" 1st test method");
    }
	
	@Test
    public void Test2() {
    	
    	System.out.println(" 2nd test method");
    }
    
	@AfterMethod
    public void afterMethod() {
		
		System.out.println("AfterMethod method");
	}
    
	@AfterClass
    public void afterClass() {
		
		System.out.println("AfterClass method");
	}
    
    @AfterTest
    public void afterTest() {
		
		System.out.println("AfterTest method");
	}
    
    @AfterSuite
    public void afterSuite() {
		
		System.out.println("AfterSuite method");
	}

}
