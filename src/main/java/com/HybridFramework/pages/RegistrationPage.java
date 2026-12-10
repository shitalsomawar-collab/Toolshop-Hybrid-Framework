
package com.HybridFramework.pages;

import com.HybridFramework.Base.DriverManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.HybridFramework.Base.Keyword;
import com.HybridFramework.utils.TestData;
import com.HybridFramework.utils.WaitFor;

public class RegistrationPage {
	
	/*
	 * static Faker faker= new Faker(); public static String
	 * randommailID=faker.internet().emailAddress(); public static String
	 * password="Simmi@199119"; public static String
	 * invalidrandomemailId=faker.name().username();
	 */
	
	// Sign in link
    @FindBy(xpath = "//a[@data-test='nav-sign-in']")
    WebElement SigninLink;

    // Register link
    @FindBy(xpath = "//a[text()='Register your account']")
    WebElement RegisterLink;

    // First name
    @FindBy(xpath = "//input[@id='first_name']")
    WebElement Fnametxbx;

    // Last name
    @FindBy(xpath = "//input[@id='last_name']")
    WebElement Lnametxbx;

    // Date of birth
    @FindBy(xpath = "//input[@id='dob']")
    WebElement Datetxbx;

    // Country dropdown
    @FindBy(xpath = "//select[@id='country']")
    WebElement CoutryDrpdwn;

    // Postal code
    @FindBy(xpath = "//input[@id='postal_code']")
    WebElement PostalCodetxbx;

    // House number
    @FindBy(id = "house_number")
    WebElement Housnotxbx;

    // Phone number
    @FindBy(xpath = "//input[@id='phone']")
    WebElement Phnotxbx;

    // Email
    @FindBy(xpath = "//input[@id='email']")
    WebElement Emailtxbx;

    // Password
    @FindBy(xpath = "//input[@id='password']")
    WebElement Passtxbx;

    // Register button
    @FindBy(xpath = "//button[@type='submit']")
    WebElement Registerbtn;
    
    //First name error message
    @FindBy(css="div#first_name-error>div")
    WebElement FnameErrormsg;

    //Last name error message
    @FindBy(css="div#last_name-error>div")
    WebElement LnameErrormsg;
    
    //DOB error msg
    @FindBy(css="#dob-error>div:nth-child(2)")
    WebElement DobErrorMsg;
    
    //Email error msg
    @FindBy(css="#email-error>div:nth-child(1)")
    WebElement EmailErrorMsg;
    
    //Phone no error msg
    @FindBy(css="#phone-error>div:nth-child(1)")
    WebElement PhonenoErrorMsg;
    
    
    //invalid email error msg
    @FindBy(css="#email-error>div:nth-child(1)")
    WebElement InvalidEmailErrorMsg;
    
  //Password error msg
    @FindBy(css="#password-error>div:nth-child(1)")
    WebElement PasswordErrorMsg;
    
    
    // Constructor
    public RegistrationPage() {

    	PageFactory.initElements(DriverManager.getDriver(), this);
    }
    
    public void clickOnSignin()
    {
    	WaitFor.visibilityOfElement(SigninLink);
    	WaitFor.clickable(SigninLink);
    	Keyword.clickOn(SigninLink);
    	WaitFor.urlContains("auth/login");
    }
    public void clickOnRegisterLink()
    {
    	WaitFor.visibilityOfElement(RegisterLink);
    	WaitFor.clickable(RegisterLink);
    	Keyword.clickOn(RegisterLink);;
    }
    
    public void enterFname()
    {
    	Keyword.enterText(Fnametxbx,"Ram");
    }
    
    public void enterLname()
    {
    	Keyword.enterText( Lnametxbx,"Avasthi");
    }
    
    public void enterDateOfBirth()
    {
    	Keyword.enterText(Datetxbx, "1998-04-13");
    }
    public void selectCountryFromDrpDwn()
    {
    	WaitFor.visibilityOfElement(CoutryDrpdwn);
    	WaitFor.clickable(CoutryDrpdwn);
    	Keyword.countryDropDown(CoutryDrpdwn, 3);
    }
    
    public void enterPostalCode()
    {
    	WaitFor.visibilityOfElement(PostalCodetxbx);
    	Keyword.enterText(PostalCodetxbx, "500056");
    }
    public void enterHouseNumber()
    {
    	WaitFor.visibilityOfElement(Housnotxbx);
    	Keyword.enterText(Housnotxbx, "42");
    }
    
    //Street,City and state take the values automatically
    
    public void enterPhoneNumber()
    {
    	WaitFor.visibilityOfElement(Phnotxbx);
    	Keyword.enterText(Phnotxbx, "898989090998");
    }
    
    public void enterEmailAddress()
    {
    	WaitFor.visibilityOfElement(Emailtxbx);
    	Keyword.enterText(Emailtxbx,TestData.randommailID);
    }
    
    public void enterPassword()
    {
    	WaitFor.visibilityOfElement(Passtxbx);
    	Keyword.enterText(Passtxbx,TestData.password);
    }
    
    public void clickOnregsrBtn()
    {
    	WaitFor.visibilityOfElement(Registerbtn);
    	WaitFor.clickable(Registerbtn);
    	Registerbtn.click();
    	//WaitFor.urlContains("/auth/login");
    }
    
    public String getFnameErrormsg()
    {
    	WaitFor.visibilityOfElement(FnameErrormsg);
    	return FnameErrormsg.getText();
    	
    }
    public String getLnameErrormsg()
    {
    	WaitFor.visibilityOfElement(LnameErrormsg);
    	return LnameErrormsg.getText();
    	
    }
    public String getDobErrormsg()
    {
    	WaitFor.visibilityOfElement(DobErrorMsg);
    	return DobErrorMsg.getText();
    	
    }
    
    public String getEmailErrormsg()
    {
    	WaitFor.visibilityOfElement(EmailErrorMsg);
    	return EmailErrorMsg.getText();
    	
    }
    
    public String getPhoneErrormsg()
    {
    	WaitFor.visibilityOfElement(PhonenoErrorMsg);
    	return PhonenoErrorMsg.getText();
    	
    }
    
    public void enterInvalidEmail()
    {
    	WaitFor.visibilityOfElement(Emailtxbx);
    	Keyword.enterText(Emailtxbx,TestData.invalidrandomemailId);
    	
    	
    }
    public String getInvalidEmailErrormsg()
    {
    	WaitFor.visibilityOfElement(InvalidEmailErrorMsg);
    	return InvalidEmailErrorMsg.getText();
    	
    }
    
    
    public String getPasswordErrormsg()
    {
    	WaitFor.visibilityOfElement(PasswordErrorMsg);
    	return PasswordErrorMsg.getText();
    	
    }
    
    public void registerNewUser() {
    	clickOnSignin();
        clickOnRegisterLink();
        enterFname();
        enterLname();
        enterDateOfBirth();
        selectCountryFromDrpDwn();
        enterPostalCode();
        enterHouseNumber();
        enterPhoneNumber();
        enterEmailAddress();
        enterPassword();
        clickOnregsrBtn();
    }
    
    
}

