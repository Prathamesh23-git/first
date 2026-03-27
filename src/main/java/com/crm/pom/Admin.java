package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.crm.BaseClass.BaseClassOrangeHRM;

public class Admin  {
	
	

	  @FindBy(xpath="//span[text()='Admin']")
      private WebElement admin;

     
	  @FindBy(xpath = "//span[text()='User Management ']")
	  private WebElement userManagementDrop ;
	  
	  @FindBy(xpath="//span[text()='Job ']")
	  private WebElement jobDrop;
	  
	  @FindBy(xpath="//span[text()='Organization ']")
	  private WebElement  organizationDrop;

	  @FindBy(xpath = "//span[text()='Qualifications ']")
	  private WebElement qualificationsDrop ;
	  
	  @FindBy(xpath="//span[text()='Nationalities']")
	  private WebElement nationalityDrop;
	  
	  @FindBy(xpath="//span[text()='Corporate Branding']")
	  private WebElement corporateBrandingDrop;
	  
	  @FindBy(xpath="//span[text()='Configuration ']")
	  private WebElement configurationDrop;
	  
	  @FindBy(xpath ="//div[@class='oxd-select-text-input'][1]")
	  private WebElement userRoleTF;
	  
	  @FindBy(xpath ="//div[@class='oxd-autocomplete-text-input oxd-autocomplete-text-input--active']")
	  private WebElement employeeNameTF;
	  
	  
	  @FindBy(xpath ="//button[@class='oxd-button oxd-button--medium oxd-button--ghost']")
	  private WebElement resetButton;
	  
	  
	  @FindBy(xpath ="//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")
	  private WebElement searchButton;
	  
	  
	  @FindBy(xpath ="//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	  private WebElement addButton;
	  
	  

	  @FindBy(xpath ="//i[@class='oxd-icon bi-caret-up-fill']")
	  private WebElement upArrow;
	  
	  
	  // Getter methods
	  
	  public Admin(WebDriver driver) {
		  PageFactory.initElements(driver, this);
	  }
	  
	  
	  
	  public WebElement admin() {
		  return admin;
	  }
	  
	  public WebElement userManagementDrop() {
		  return userManagementDrop;
	  }
	  
	  public WebElement jobDrop() {
		  return jobDrop;
	  }
	  
	  public WebElement organization() {
		  return organizationDrop;
	  }
	
	  public  WebElement qualification () {
    	  
	 	     return qualificationsDrop;
	       }
	  
      public  WebElement nationalityDrop () {
    	  
 	     return nationalityDrop;
       }
      
      
      public  WebElement corporateBrandingDrop () {
    	  
  	     return corporateBrandingDrop;
        }

      public  WebElement configurationDrop () {
    	  
   	     return configurationDrop;
         }

      
      public  WebElement  userRoleTF() {
    	  
    	     return userRoleTF;
          }

      public  WebElement  employeeNameTF() {
    	  
 	     return employeeNameTF;
       }
	
      
      public  WebElement resetButton() {
    	  
  	     return resetButton;
        }
	
	
      public  WebElement searchButton() {
    	  
   	     return searchButton;
         }
      
      public  WebElement addButton() {
    	  
    	     return addButton;
          }
      
      public  WebElement upArrow() {
    	  
 	     return upArrow;
       }
  }

