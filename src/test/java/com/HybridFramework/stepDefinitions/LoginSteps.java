package com.HybridFramework.stepDefinitions;

import static org.testng.Assert.assertEquals;

import com.HybridFramework.Base.DriverManager;
import com.HybridFramework.Base.Keyword;
import com.HybridFramework.pages.LoginPage;
import com.HybridFramework.pages.RegistrationPage;
import com.HybridFramework.utils.WaitFor;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	
	LoginPage login; 
	RegistrationPage registration;
	
	/*
	 * @Given("User should be on Login page") public void
	 * User_should_be_on_Login_page() {
	 * 
	 * registration.clickOnSignin(); WaitFor.urlContains("auth/login");
	 * //registration.clickOnRegisterLink(); //registration.registerNewUser();
	 * login= new LoginPage();
	 * 
	 * }
	 */
	
	@Given("User should be on login page")
	public void User_should_be_on_login_page()
	{
		registration=new RegistrationPage();
		System.out.println("Current URL before clicking: "
		        + DriverManager.getDriver().getCurrentUrl());
		registration.clickOnSignin();
		System.out.println("Clicked on Sign In");
		//WaitFor.urlContains("auth/login");
		System.out.println("Current URL after clicking: "
		        + DriverManager.getDriver().getCurrentUrl());
		login= new LoginPage();
		
	}
	
	@When("User enters valid credentials")
	public void User_enters_valid_credentials()
	{
		WaitFor.urlContains("auth/login");
		//login= new LoginPage();
		login.enterEmail();
		login.enterPass();
		
	}
	
	@And("User clicks on Login button")
	public void User_clicks_on_Login_button()
	{
		//login= new LoginPage();
		
		login.clickOnLoginbtn();
	}
	
	@Then("User should be redirected on MyAccount page")
	public void User_should_be_redirected_on_MyAccount_page()
	{
		WaitFor.urlContains("/account");
		assertEquals(DriverManager.getDriver().getCurrentUrl(),
                "https://practicesoftwaretesting.com/account");
	}
	
	//Scenario second invalid email and valid password
	
	
	@When("User enters invalid email and valid password")
	public void User_enters_invalid_email_and_valid_password ()
	{
		//login= new LoginPage();
		login.enterInvalidEmail();
		login.enterPass();
		
	}
	
	@Then("User should see invalid email validation message")
	public void User_should_see_invalid_email_validation_message()
	{
		//login= new LoginPage();
		assertEquals(login.getInvalidemailerrmsg(),"Email format is invalid");
	}
	
	
	//3.Scenario valid email & invalid password
	@When("User enters valid email and invalid password")
	public void User_enters_valid_email_and_invalid_password()
	{
		//login= new LoginPage();
		login.enterEmail();
		login.enterInvalidPassword();;
	}
	
	@Then("User should see invalid password validation message")
	public void User_should_see_invalid_password_validation_message()
	{
		//login= new LoginPage();
		assertEquals(login.getInvalipassmsg(),"Invalid email or password");
	}
	
	//4.Invalid Credentials
	@When("User enters invalid credentials")
	public void User_enters_invalid_credentials()
	{
		//login= new LoginPage();
		login.enterInvalidEmail();;
		login.enterInvalidPassword();;
	}
	
	@Then("User should see invalid credentials validation message")
	public void User_should_see_invalid_credentials_validation_message()
	{
		//login= new LoginPage();
		assertEquals(login.getInvalidemailerrmsg(),"Email format is invalid");
	}
	
	//5.Blank cedentials
	@When("User enters blank credentials")
	public void User_enters_blank_credentials()
	{
		//login.enterInvalidEmail();
		//login.enterInvalidPassword();
	}
	
	@Then("User should see blank credentials validation message")
	public void User_should_see_blank_credentials_validation_message()
	{
		//login= new LoginPage();
		assertEquals(login.getNullEmailmsg(),"Email is required");
		assertEquals(login.getNullPassmsg(),"Password is required");
	}
	
	
	//5.Blank Email
		@When("User enters blank Email and valid password")
		public void User_enters_blank_Email()
		{
			//login= new LoginPage();
			//login.enterInvalidEmail();
			login.enterPass();
		}
		
		@Then("User should see blank Email validation message")
		public void User_should_see_blank_Email_validation_message()
		{
			//login= new LoginPage();
			assertEquals(login.getNullEmailmsg(),"Email is required");
			//assertEquals(login.getNullPassmsg(),"Password is required");
		}
		
		//6.Blank Password
				@When("User enters valid Email and blank password")
				public void User_enters_blank_password()
				{
					//login= new LoginPage();
					login.enterEmail();
					//login.enterInvalidPassword();
				}
				
				@Then("User should see blank password validation message")
				public void User_should_see_blank_password_validation_message()
				{
					//login= new LoginPage();
					//assertEquals(login.getNullEmailmsg(),"Email is required");
					assertEquals(login.getNullPassmsg(),"Password is required");
				}
				
		
		
	

}
