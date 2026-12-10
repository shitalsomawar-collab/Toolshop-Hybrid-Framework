
package com.HybridFramework.stepDefinitions;

import com.HybridFramework.pages.*;
import com.HybridFramework.utils.WaitFor;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HandToolSteps {

	RegistrationPage registrationpage=new RegistrationPage();
	LoginPage loginpage = new LoginPage();
	Categories categories= new Categories();
	HandToolProductPage handtoolproductpage= new HandToolProductPage();
	InvoicePage invoicePage= new InvoicePage();


	// ========== LOGIN BACKGROUND ==========



	@Given("user is on the login page")
	public void userIsOnLoginPage() {


		registrationpage.clickOnSignin();

		WaitFor.urlContains("auth/login");
	}


	@Given("User login with valid credentials")
	public void userloginswithvalidcredentials()
	{
		loginpage.enterEmail();
		loginpage.enterPass();
		loginpage.clickOnLoginbtn();
		WaitFor.urlContains("/account");


	}



	@Then("user should be redirected to My Account page")
	public void userShouldBeRedirectedToMyAccount() {

		WaitFor.urlContains("/account");
	}


	// ========== PRODUCT CATEGORIES ==========

	@When("user navigates to Categories")
	public void userNavigatesToCategories() {


		categories.clickonCategoriesBtn();
	}

	@And("user selects Hand Tools category")
	public void userSelectsHandToolsCategory() {

		categories.clickonHandToolsBtn();


	}


	// ========== PRODUCT VALIDATION ==========

	@Then("Hand Tools products should be displayed")
	public void handToolsProductsShouldBeDisplayed() {

		handtoolproductpage.verifyHandToolsProductsDisplayed();
	}


	// ========== PRODUCT SELECTION ==========

	@And("user selects a Hand Tools product")
	public void userSelectsHandToolsProduct() {

		handtoolproductpage.clickOnproductimage();
	}


	// ========== ADD TO CART ==========

	@And("user adds the product to cart")
	public void userAddsProductToCart() {

		handtoolproductpage.clickOnaddtocartbtn();
	}

	@And("user clicks  on cart")
	public void userclicksoncart() {

		handtoolproductpage.clickOnCart();
	}



	@Then("product should be added to cart")
	public void productShouldBeAddedToCart() {

		handtoolproductpage.verifyProductAddedToCart();
	}


	// ========== CART ==========

	@When("user opens the shopping cart")
	public void userOpensShoppingCart() {

		handtoolproductpage.clickOnCart();
	}


	// ========== CHECKOUT ==========

	@When("user proceeds to checkout")
	public void userProceedsToCheckout() {

		handtoolproductpage.clickOnCart();
		handtoolproductpage.clickOnProceed1();
		handtoolproductpage.clickOnProceed2();
		handtoolproductpage.enterHouseNumber();
		//handtoolproductpage.clickOnProceed2();
		handtoolproductpage.clickOnProceed3();
	}


	// ========== PAYMENT ==========

	@And("user selects an available payment method")
	public void userSelectsPaymentMethod() {

		handtoolproductpage.selectPaymentMethod();
	}

	@And("user confirms the order")
	public void userConfirmsOrder() {

		handtoolproductpage.clickOnCheckPayment();

		handtoolproductpage.clickOnConfirm();
	}

	@Then("order confirmation should be displayed")
	public void orderConfirmationShouldBeDisplayed() {


		handtoolproductpage.verifyOrderConfirmationMessage();
		//invoicePage.getInvoicenumber();

	}

}
