package com.HybridFramework.stepDefinitions;

import com.HybridFramework.Base.DriverManager;
import org.testng.Assert;

import com.HybridFramework.Base.Keyword;
import com.HybridFramework.pages.Categories;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;



public class CategoriesSteps{

    Categories categories = new Categories();

    @When("the user clicks on the Categories button")
    public void the_user_clicks_on_the_categories_button() {

        categories.clickonCategoriesBtn();
    }

    @Then("the available product categories should be displayed")
    public void the_available_product_categories_should_be_displayed() {

        Assert.assertTrue(
                DriverManager.getDriver().getPageSource().contains("Hand Tools"));

        Assert.assertTrue(
                DriverManager.getDriver().getPageSource().contains("Power Tools"));

        Assert.assertTrue(
                DriverManager.getDriver().getPageSource().contains("Other"));

        Assert.assertTrue(
                DriverManager.getDriver().getPageSource().contains("Special Tools"));

        Assert.assertTrue(
                DriverManager.getDriver().getPageSource().contains("Rentals"));
    }

    @When("the user selects {string} category")
    public void the_user_selects_category(String category) {

        switch(category) {

        case "Hand Tools":
            categories.clickonHandToolsBtn();
            break;

        case "Power Tools":
            categories.clickonPowerToolsBtn();
            break;

        case "Other":
            categories.clickonOtherBtn();
            break;

        case "Special Tools":
            categories.clickonSpecialToolsBtn();
            break;

        case "Rentals":
            categories.clickonRentalsBtn();
            break;

        default:
            throw new IllegalArgumentException(
                "Invalid category: " + category);
        }
    }

    @Then("the products belonging to that category should be displayed")
    public void the_products_belonging_to_that_category_should_be_displayed() {

        // Add product listing verification here
        Assert.assertTrue(
                DriverManager.getDriver().getPageSource().contains("product"),
            "Products are not displayed");
    }
}

	 
	


