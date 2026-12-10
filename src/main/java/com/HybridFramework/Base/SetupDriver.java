package com.HybridFramework.Base;
import com.HybridFramework.Exceptions.NoSuchBrowserException;
import com.HybridFramework.pages.RegistrationPage;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class SetupDriver {
	
	Keyword key=new Keyword();
	@Before
	public void setup() throws NoSuchBrowserException
	{
		key.openBrowser("Chrome");
		key.openUrl("https://practicesoftwaretesting.com/");
        DriverManager.getDriver().manage().window().maximize();
	}
	
	/*
	 * @Before(value ="@RegisterUser", order = 1) public void registerUser() {
	 * 
	 * RegistrationPage registration = new RegistrationPage();
	 * 
	 * registration.registerNewUser(); }
	 */
	
	@After
	public void tearDown()
	{

        key.closeBrowser();
	}

}
