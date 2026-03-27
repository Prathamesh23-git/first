package HelperMethods;

import static org.testng.Assert.fail;

import org.testng.annotations.Test;

public class DependsOnMethods {
	
	  
	
	@Test
	public void createAccount() {
		
		System.out.println("account is created");
		fail("account not created succsesfully ");
	}
	
	@Test(dependsOnMethods = "createAccount")
     public void updateAccount() {
		
		System.out.println("account is Updated");
	}
     
	@Test(dependsOnMethods = "updateAccount")
     public void deleteAccount() {
 		
 		System.out.println("account is Deleted ");
 	}
}


