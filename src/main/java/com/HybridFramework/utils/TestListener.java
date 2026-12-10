package com.HybridFramework.utils;

import com.HybridFramework.Base.DriverManager;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.HybridFramework.Base.Keyword;
import com.assertthat.selenium_shutterbug.core.Shutterbug;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) 
    {
    		Shutterbug.shootPage(DriverManager.getDriver()).save();

            System.out.println("Screenshot captured successfully!");

       
        }
    }
