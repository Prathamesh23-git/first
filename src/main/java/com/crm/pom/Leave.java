package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Leave {
	
	@FindBy(xpath="//span[text()='Leave']")
	private WebElement leave;
	
	@FindBy(xpath="//a[text()='Apply']")
	private WebElement applyButton;
	
	@FindBy(xpath="//a[text()='My Leave']")
	private WebElement myLeaveButton;
	
	@FindBy(xpath="//span[text()='Entitlements ']")
	private WebElement entitlemenetDrop;
	
	@FindBy(xpath="//span[text()='Reports ']")
	private WebElement reportsDrop;
	
	@FindBy(xpath="//span[text()='Configure ']")
	private WebElement configureDrop;
	
	@FindBy(xpath="//a[text()='Leave List']")
	private WebElement leaveListButton;
	
	@FindBy(xpath="//a[text()='Assign Leave']")
	private WebElement assignLeaveDrop;
	
	@FindBy(xpath="//label[text()='From Date']/../following-sibling::div")
	private WebElement fromDateTF;
	
	@FindBy(xpath="//label[text()='To Date']/../following-sibling::div")
	private WebElement toDateTF;
	
	@FindBy(xpath="(//label[text()='Show Leave with Status']/../following-sibling::div/div/div/div)[1]")
	private WebElement showLeaveWithStatusTF;
	
	
	@FindBy(xpath="//label[text()='Leave Type']/../following-sibling::div")
	private WebElement leaveTypeTF;
	
	@FindBy(xpath="//label[text()='Employee Name']/../following-sibling::div")
	private WebElement employeeNameTF;
	
	@FindBy(xpath="//label[text()='Sub Unit']/../following-sibling::div")
	private WebElement subUnitDrop;
	
	@FindBy(xpath="//span[@class='oxd-switch-input oxd-switch-input--active --label-right']")
	private WebElement toggleButton;
	
	
	@FindBy(xpath ="//button[@class='oxd-button oxd-button--medium oxd-button--ghost']")
	  private WebElement resetButton;
	  
	  
	  @FindBy(xpath ="//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")
	  private WebElement searchButton;
	  
	  
	  @FindBy(xpath ="//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	  private WebElement addButton;
	
	
	
	
	// Constructor
	public Leave(WebDriver driver) {
		  PageFactory.initElements(driver, this);
		  
	  }
	
	
	
	
	// Getter Methods

	public WebElement leave() {
		return leave;
	}
	
	public WebElement applyButton() {
		  return applyButton;
	  }
	
	public WebElement myLeaveButton() {
		  return myLeaveButton;
	  }
	
	public WebElement entitlemenetDrop() {
		  return entitlemenetDrop;
		  
	  }
	
	public WebElement  reportsDrop() {
		  return reportsDrop;
		  
	  }
	
	public WebElement configureDrop() {
		  return configureDrop;
		  
	  }
	
	public WebElement leaveListButton() {
		  return leaveListButton;
		  
	  }
	
	public WebElement assignLeaveDrop() {
		  return assignLeaveDrop;
		  
	  }
	
	public WebElement fromDateTF() {
		  return fromDateTF;
		  
	  }
	
	public WebElement toDateTF() {
		  return toDateTF;
		  
	  }
	
	public WebElement showLeaveWithStatusTF() {
		  return showLeaveWithStatusTF;
		  
	  }
	
	public WebElement leaveTypeTF() {
		  return leaveTypeTF;
		  
	  }
	
	public WebElement employeeNameTF() {
		  return employeeNameTF;
		  
	  }
	
	public WebElement subUnitDrop() {
		  return subUnitDrop;
		  
	  }
	
	public WebElement toggleButton() {
		  return toggleButton;
		  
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
