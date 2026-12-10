package com.HybridFramework.pages;

import com.HybridFramework.Base.DriverManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.HybridFramework.Base.Keyword;
import com.HybridFramework.utils.WaitFor;

public class InvoicePage {
	
	
	public InvoicePage()
	{
		PageFactory.initElements(DriverManager.getDriver(), this);
	}
	
	@FindBy(css = "a.btn.btn-sm.btn-primary.mr-1")
	WebElement Detailsbtn;

	@FindBy(css = "input#invoice_number")
	WebElement InvoiceNumber;
	
	
	public void clickOnDetails()
	{
		WaitFor.visibilityOfElement(Detailsbtn);
		WaitFor.clickable(Detailsbtn);
		Keyword.clickOn(Detailsbtn);
		
	}
	
	public String getInvoicenumber()
	{
		WaitFor.visibilityOfElement(InvoiceNumber);

	    String invoice = InvoiceNumber.getAttribute("value");

	    System.out.println("Generated Invoice Number: " + invoice);

	    return invoice;
		
	}
	
	public void verifyInvoicenumber()
	{
	    String invoice = getInvoicenumber();

	    Assert.assertTrue(
	        invoice.matches("INV-\\d{10}"),
	        "Invalid Invoice Number: " + invoice
	    );
	}



}
