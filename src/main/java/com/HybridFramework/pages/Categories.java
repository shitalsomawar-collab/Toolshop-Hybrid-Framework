package com.HybridFramework.pages;

import java.util.List;

import com.HybridFramework.Base.DriverManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.HybridFramework.Base.Keyword;
import com.HybridFramework.utils.WaitFor;

public class Categories {

	public Categories() {
		PageFactory.initElements(DriverManager.getDriver(), this);
	}
	
	@FindBy(xpath="//button[text()=\" Categories \"]")
	WebElement Categoriesbtn;
	
	@FindBy(xpath="//a[text()=\"Hand Tools\"]")
	WebElement Handtoolsbtn;
	
	@FindBy(xpath="//a[text()=\"Power Tools\"]")
	WebElement Powertoolsbtn;
	
	@FindBy(xpath="//a[text()=\"Other\"]")
	WebElement Otherbtn;
	
	@FindBy(xpath="//a[text()=\"Special Tools\"]")
	WebElement SpecialToolsbtn;
	
	@FindBy(xpath="//a[text()=\"Rentals\"]")
	WebElement Rentalsbtn;
	
	@FindBy(xpath="//a[text()=\"Rentals\"]")
	List<WebElement> CategoriesList;
	
	public void clickonCategoriesBtn()
	{
		WaitFor.visibilityOfElement(Categoriesbtn);
		WaitFor.clickable(Categoriesbtn);
		Keyword.clickOn(Categoriesbtn);
	}
	
	public void clickonHandToolsBtn()
	{
		WaitFor.visibilityOfElement(Handtoolsbtn);
		WaitFor.clickable(Handtoolsbtn);
		Keyword.clickOn(Handtoolsbtn);
	}
	
	public void clickonPowerToolsBtn()
	{
		WaitFor.visibilityOfElement(Powertoolsbtn);
		WaitFor.clickable(Powertoolsbtn);
		Keyword.clickOn(Powertoolsbtn);
	}
	
	public void clickonOtherBtn()
	{
		WaitFor.visibilityOfElement(Otherbtn);
		WaitFor.clickable(Otherbtn);
		Keyword.clickOn(Otherbtn);
	}
	
	public void clickonSpecialToolsBtn()
	{
		WaitFor.visibilityOfElement(SpecialToolsbtn);
		WaitFor.clickable(SpecialToolsbtn);
		Keyword.clickOn(SpecialToolsbtn);
	}
	
	public void clickonRentalsBtn()
	{
		WaitFor.visibilityOfElement(Rentalsbtn);
		WaitFor.clickable(Rentalsbtn);
		Keyword.clickOn(Rentalsbtn);
	}

}
