package com.HybridFramework.Base;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.Select;

import com.HybridFramework.Exceptions.InvalidLocatorException;
import com.HybridFramework.Exceptions.NoSuchBrowserException;

public class Keyword {
	
	public  RemoteWebDriver driver;
	
	public void openBrowser(String browser) throws NoSuchBrowserException
	{
		if(browser.equalsIgnoreCase("Chrome"))
		{
			ChromeOptions options = new ChromeOptions();
			 
		      Map<String, Object> prefs = new HashMap<>();


			prefs.put("autofill.profile_enabled", false);
			prefs.put("autofill.enabled", false);
			options.setExperimentalOption("prefs", prefs);
			//driver = new ChromeDriver(options);
			DriverManager.setDriver(new ChromeDriver());
		}
		else if(browser.equalsIgnoreCase("Firefox"))
		{
			//driver=new FirefoxDriver();
			DriverManager.setDriver(new FirefoxDriver());
		}
		else if(browser.equalsIgnoreCase("Safari"))
		{
			//driver=new SafariDriver();
			DriverManager.setDriver(new SafariDriver());

		}
		else if(browser.equalsIgnoreCase("Edge"))
		{
			//driver=new EdgeDriver();
			DriverManager.setDriver(new EdgeDriver());
		}
		else
		{
			throw new NoSuchBrowserException(browser);
		}
		//DriverManager.setDriver(driver);
	}
	
	public void closeBrowser()
	{
		RemoteWebDriver driver = DriverManager.getDriver();

		if (driver != null) {
			driver.quit();
			driver = null;
			DriverManager.setDriver(null);
		}
	}
	
	public void openUrl(String url)
	{
		DriverManager.getDriver().get(url);;
		//driver.get(url);
		//driver.manage().window().maximize();
	}
	
public static WebElement getElement(String locator) throws InvalidLocatorException
	
	{
		String locatorType=locator.split("##")[0];
		String locatorValue=locator.split("##")[1];
		
		if (locatorType.equalsIgnoreCase("id")) {
			return DriverManager.getDriver().findElement(By.id(locatorValue));
		} else if (locatorType.equalsIgnoreCase("name")) {
			return DriverManager.getDriver().findElement(By.name(locatorValue));
		} else if (locatorType.equalsIgnoreCase("xpath")) {
			return DriverManager.getDriver().findElement(By.xpath(locatorValue));
		} else if (locatorType.equalsIgnoreCase("className")) {
			return DriverManager.getDriver().findElement(By.className(locatorValue));
		}
		 else if (locatorType.equalsIgnoreCase("cssSelector")) {
			 return DriverManager.getDriver().findElement(By.cssSelector(locatorValue));
		} else if (locatorType.equalsIgnoreCase("linkText")) {
			return DriverManager.getDriver().findElement(By.linkText(locatorValue));
		} else if (locatorType.equalsIgnoreCase("partialLinkText")) {
			return DriverManager.getDriver().findElement(By.partialLinkText(locatorValue));
		} else if (locatorType.equalsIgnoreCase("tagName")) {
			return DriverManager.getDriver().findElement(By.tagName(locatorValue));
		}
		 else {
			 throw new InvalidLocatorException(locator);
		    }
	}
 
	public static void ClickOn(String locator ) throws InvalidLocatorException
	{
		
		getElement(locator).click();
		
	}
	
	public static void enterText(String locator,String text) throws InvalidLocatorException
	{
		getElement(locator).sendKeys(text);;
		
	}
	
	public static void selectElement(String locator,int index) throws InvalidLocatorException
	{
		
		Select country=new Select(Keyword.getElement(locator));
	    country.selectByIndex(index);
	
	}
	
	public static String getText(String locator) throws InvalidLocatorException
	{
		return getElement(locator).getText();
		
	}
	
	//=====================================================================================//
	
	public static void clickOn(WebElement element)
	{
		element.click();
	}
	
	public static void enterText(WebElement element,String text)
	{
		element.sendKeys(text);
	}
	
	public static void countryDropDown(WebElement element,int index)
	{
		element.click();
		Select sc= new Select(element);
		sc.selectByIndex(index);
				
	}
	
	public static String getText(WebElement element)
	{
		return element.getText();
	}
	
	
	
	
	
	
	
}
