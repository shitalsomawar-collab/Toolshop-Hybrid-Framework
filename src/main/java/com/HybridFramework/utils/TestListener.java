package com.HybridFramework.utils;

import com.HybridFramework.Base.DriverManager;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.HybridFramework.Base.Keyword;
import com.assertthat.selenium_shutterbug.core.Shutterbug;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        try {
                if (DriverManager.getDriver() != null)
                {
                    Shutterbug.shootPage(DriverManager.getDriver()).save();
                    System.out.println("Screenshot captured successfully!");
                }
                else {
                    System.out.println("Screenshot skipped- driver is null");
                }
        } catch (Exception e) {
            System.out.println("Screenshot skipped- driver is null"+e.getMessage());
        }
        }
    }