
package com.HybridFramework.stepDefinitions;
import static org.testng.Assert.assertEquals;

import com.HybridFramework.Base.DriverManager;
import org.testng.Assert;

import com.HybridFramework.Base.Keyword;
import com.HybridFramework.pages.RegistrationPage;
import com.HybridFramework.utils.WaitFor;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegistrationSteps {

    RegistrationPage registration;

    @Given("User is on the registration page")
    public void user_is_on_the_registration_page() {

        // Initialize RegistrationPage
        registration = new RegistrationPage();

        // Navigate to registration page
        registration.clickOnSignin();
        registration.clickOnRegisterLink();
    }

    @When("User enters all mandatory registration details")
    public void user_enters_all_mandatory_registration_details() {

        registration.enterFname();
        registration.enterLname();
        registration.enterDateOfBirth();
        registration.selectCountryFromDrpDwn();
        registration.enterPostalCode();
        registration.enterHouseNumber();
        registration.enterPhoneNumber();
        registration.enterEmailAddress();
        registration.enterPassword();
    }
    
     @When("User clicks on Registration button")
    public void user_clicks_on_registration_button() {

        registration.clickOnregsrBtn();
    }
    
    // 1. Valid registration
    @Then("User should be redirected to Login page")
    public void user_should_be_redirected_to_login_page() {
    		WaitFor.urlContains("auth/login");
    		assertEquals(DriverManager.getDriver().getCurrentUrl(),
                "https://practicesoftwaretesting.com/auth/login");
    }
    
    @When("User enters registration details with blank first name")
    public void User_enters_registration_details_with_blank_first_name() {
    	//do not enter first name
        registration.enterLname();
        registration.enterDateOfBirth();
        registration.selectCountryFromDrpDwn();
        registration.enterPostalCode();
        registration.enterHouseNumber();
        registration.enterPhoneNumber();
        registration.enterEmailAddress();
        registration.enterPassword();
    }
    
    // 2. Blank first name
    @Then("First name validation message should be displayed")
    public void first_name_validation_message_should_be_displayed() {
        assertEquals(registration.getFnameErrormsg(),
                "First name is required");
    }
    
    @When("User enters registration details with blank last name")
    public void user_enters_registration_details_with_blank_last_name() {

        registration.enterFname();

        // Do not enter last name

        registration.enterDateOfBirth();
        registration.selectCountryFromDrpDwn();
        registration.enterPostalCode();
        registration.enterHouseNumber();
        registration.enterPhoneNumber();
        registration.enterEmailAddress();
        registration.enterPassword();
    }
    
    
    // 3. Blank last name
    @Then("Last name validation message should be displayed")
    public void last_name_validation_message_should_be_displayed() {
        Assert.assertEquals(registration.getLnameErrormsg(),
                "Last name is required");
    }
    
    @When("User enters registration details with blank DOB")
    public void user_enters_registration_details_with_blank_DOB() {

        registration.enterFname();
        registration.enterLname();
        
      ///  registration.enterDateOfBirth();
        registration.selectCountryFromDrpDwn();
        
        registration.enterPostalCode();
        registration.enterHouseNumber();
        registration.enterEmailAddress();
        registration.enterPhoneNumber();
        registration.enterPassword();
    }

    // 4. Blank DOB
    @Then("DOB validation message should be displayed")
    public void DOB_validation_message_should_be_displayed() {
        Assert.assertEquals(registration.getDobErrormsg(),
                "Date of Birth is required");
    }
    
    
    @When("User enters registration details with blank Email")
    public void user_enters_registration_details_with_blank_Email() {

        registration.enterFname();
        registration.enterLname();
        registration.enterDateOfBirth();
        registration.selectCountryFromDrpDwn();
        registration.enterPostalCode();
        registration.enterHouseNumber();
        //blank email
        registration.enterPhoneNumber();
        registration.enterPassword();
    }

    // 5. Blank Email
    @Then("Email validation message should be displayed")
    public void Email_validation_message_should_be_displayed() {
        Assert.assertEquals(registration.getEmailErrormsg(),
                "Email is required");
    }
    
    @When("User enters registration details with blank Phoneno")
    public void user_enters_registration_details_with_blank_Phoneno() {

        registration.enterFname();
        registration.enterLname();
        registration.enterDateOfBirth();
        registration.selectCountryFromDrpDwn();
        registration.enterPostalCode();
        registration.enterHouseNumber();
        registration.enterEmailAddress();
       //blank phoneno
        registration.enterPassword();
    }

    // 6. Blank Phoneo
    @Then("Phoneno validation message should be displayed")
    public void Phoneno_validation_message_should_be_displayed() {
        Assert.assertEquals(registration.getPhoneErrormsg(),
                "Phone is required.");
    }
    
    
    @When("User enters registration details with blank mandetory fields")
    public void user_enters_registration_details_with_blank_mandetory_fields() {

        //All fields blank
    }

    // 7. Mandetory fields Blank 
    @Then("User should not be redirected to Login page")
    public void User_should_not_be_redirected_to_Login_page() {
    	assertEquals(DriverManager.getDriver().getCurrentUrl(),
                "https://practicesoftwaretesting.com/auth/register");
    }
    
    
    @When("User enters registration details with invalid Email")
    public void user_enters_registration_details_with_invalid_email() {

    	registration.enterFname();
        registration.enterLname();
        registration.enterDateOfBirth();
        registration.selectCountryFromDrpDwn();
        registration.enterPostalCode();
        registration.enterHouseNumber();
        registration.enterPhoneNumber();
        registration.enterInvalidEmail();
        registration.enterPassword();
    }

    // 8. Invalid Email Address
    @Then("Invalidemail validation message should be displayed")
    public void Invalidemail_validation_message_should_be_displayed() {
    	assertEquals(registration.getInvalidEmailErrormsg(),
                "Email format is invalid");
    }
    
    
    
    
}
