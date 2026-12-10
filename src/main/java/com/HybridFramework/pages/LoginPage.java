package com.HybridFramework.pages;

import com.HybridFramework.Base.DriverManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.HybridFramework.Base.Keyword;
import com.HybridFramework.utils.TestData;
import com.HybridFramework.utils.WaitFor;

public class LoginPage {
	
	public LoginPage()
	{
		PageFactory.initElements(DriverManager.getDriver(), this);
	}
	
	// Login Email
	@FindBy(xpath = "//input[@id='email']")
	WebElement Loginemailtxbx;

	// Password
	@FindBy(xpath = "//input[@type='password']")
	WebElement Passwordtxbx;

	// Login Button
	//@FindBy(xpath = "//input[@data-test='login-submit']")
	//WebElement Loginbtn;
	
	@FindBy(css = "[data-test='login-submit']")
	WebElement Loginbtn;
	
	@FindBy(css="#email-error>div")
	WebElement IvalidEmailerrormsg;
	
	@FindBy(css="div.help-block")
	WebElement IvalidEmailPassworderrormsg;
	
	@FindBy(css="#email-error>div")
	WebElement NullEmailErrormsg;
	
	@FindBy(css="#password-error>div")
	WebElement NullPasswordErrormsg;
	
	
	public void enterEmail()
	{
		WaitFor.visibilityOfElement(Loginemailtxbx);
		Keyword.enterText(Loginemailtxbx, TestData.randommailID);
	}
	
	public void enterPass()
	{
		WaitFor.visibilityOfElement(Passwordtxbx);
		Keyword.enterText(Passwordtxbx,TestData.password);
	}
	
	public void enterInvalidEmail()
	{
		WaitFor.visibilityOfElement(Loginemailtxbx);
		Keyword.enterText(Loginemailtxbx, TestData.invalidrandomemailId);
	}
	
	public void enterInvalidPassword()
	{
		WaitFor.visibilityOfElement(Passwordtxbx);
		Keyword.enterText(Passwordtxbx, TestData.invalidrandomPassword);
	}
	
	
	
	public void clickOnLoginbtn()
	{
		WaitFor.visibilityOfElement(Loginbtn);
    	WaitFor.clickable(Loginbtn);
		Keyword.clickOn(Loginbtn);
	//	WaitFor.urlContains("/account");
	}
	
	public String getInvalidemailerrmsg()
	{
		WaitFor.visibilityOfElement(IvalidEmailerrormsg);
		return IvalidEmailerrormsg.getText();
	}
	
	public String getInvalipassmsg()
	{
		WaitFor.visibilityOfElement(IvalidEmailPassworderrormsg);
		return IvalidEmailPassworderrormsg.getText();
	}
	public String getNullEmailmsg()
	{
		WaitFor.visibilityOfElement(NullEmailErrormsg);
		return NullEmailErrormsg.getText();
	}
	public String getNullPassmsg()
	{
		WaitFor.visibilityOfElement(NullPasswordErrormsg);
		return NullPasswordErrormsg.getText();
	}

}
