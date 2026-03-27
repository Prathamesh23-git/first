package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PIM {
	
	@FindBy(xpath="//span[text()='PIM']")
    private WebElement PIM;
	
	
	@FindBy(xpath="//span[text()='Configuration ']")
    private WebElement configurationDrop;
	
	@FindBy(xpath="//a[text()='Employee List']")
    private WebElement employeeListButton;
	
	@FindBy(xpath="//a[text()='Add Employee']")
    private WebElement addEmployeeButton;
	
	
	@FindBy(xpath="//a[text()='Reports']")
    private WebElement reportsButton;
	
	
	 @FindBy(xpath ="//div[@class='oxd-autocomplete-text-input oxd-autocomplete-text-input--active']")
	  private WebElement employeeNameTF;
	
	 @FindBy(xpath ="//label[text()='Employee Id']/parent::div/following-sibling::div//input")
	  private WebElement employeeIdTF;
	 
	 @FindBy(xpath ="//label[text()='Employment Status']/parent::div/following-sibling::div//div[contains(@class,'select-text')]")
	  private WebElement employeeStatusDrop;
	
	
	 @FindBy(xpath ="//label[text()='Include']/../following-sibling::div/div/div")
	  private WebElement includeDrop;
	 
	 
	 @FindBy(xpath ="//label[text()='Supervisor Name']/../following-sibling::div/div/div/div/preceding-sibling::input")
	  private WebElement supervisorNameTF;
	 

	 @FindBy(xpath ="(//div[text()='-- Select --'])[2]")
	  private WebElement jobTitleDrop1;
	 
	 @FindBy(xpath ="(//div[text()='-- Select --'])[3]")
	  private WebElement subUnitDrop;
	
	
	 @FindBy(xpath ="//button[@class='oxd-button oxd-button--medium oxd-button--ghost']")
	  private WebElement resetButton;
	  
	  
	  @FindBy(xpath ="//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")
	  private WebElement searchButton;
	  
	  
	  @FindBy(xpath ="//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	  private WebElement addButton;
	
	
	
	
	
	
	
	
	
	// Constructor
	
	public PIM(WebDriver driver) {
		  PageFactory.initElements(driver, this);
		  
	  }
	
	//Getter methods
	
	public WebElement PIM() {
		  return PIM;
	  }
	
	public WebElement configurationDrop() {
		  return configurationDrop;
	  }
	
	public WebElement employeeListButton() {
		  return employeeListButton;
	  }

	public WebElement addEmployeeButton() {
		  return addEmployeeButton;
	  }
	
	public WebElement reportsButton() {
		  return reportsButton;
	  }
	
	public  WebElement  employeeNameTF() {
  	  
	     return employeeNameTF;
      }
	
	public  WebElement  employeeIdTF() {
	  	  
	     return employeeIdTF;
     }
	
	public  WebElement  employeeStatusDrop() {
	  	  
	     return employeeStatusDrop;
    }

	public  WebElement  includeDrop() {
	  	  
	     return includeDrop;
   }
	
	public  WebElement  supervisorNameTF() {
	  	  
	     return supervisorNameTF;
    }
	
	public WebElement jopbTitleDropDown() {
		return jobTitleDrop1;
		
	}
	
	public WebElement subUnitDrop() {
		return subUnitDrop;
		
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
}
