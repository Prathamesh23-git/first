package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashBoard {
	
	
	@FindBy(className = "oxd-userdropdown")
	private WebElement profile;
	
	@FindBy(linkText = "Logout")
	private WebElement logout;
	
	@FindBy(linkText = "About")
	public WebElement about;
	
	@FindBy(linkText = "Support")
	public WebElement support;
	
	@FindBy(linkText = "Change Password")
	public WebElement changePass;
	
	@FindBy(className  = "orangehrm-upgrade-link")
	public WebElement upgradeBtn;
	
	@FindBy(xpath = "//button[@title='Assign Leave']")
	public WebElement assignLeave;
	
	@FindBy(xpath = "//button[@title='Leave List']")
	public WebElement leaveList;
	
	@FindBy(xpath = "//button[@title='Timesheets']")
	public WebElement timeSheets;
	
	@FindBy(xpath = "//button[@title='Apply Leave']")
	public WebElement applyLeave;
	
	@FindBy(xpath = "//button[@title='My Leave']")
	public WebElement myLeave;
	
	@FindBy(xpath = "//button[@title='My Timesheet']")
	public WebElement myTimesheet;
	


	public DashBoard(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getProfile()
	{
		return profile;
	}
	public WebElement getLogout()
	{
		return logout;
	}

}
