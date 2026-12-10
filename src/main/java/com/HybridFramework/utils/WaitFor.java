package com.HybridFramework.utils;

import com.HybridFramework.Base.DriverManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.NoSuchElementException;

public class WaitFor {

	public static WebDriverWait getWait() {

		WebDriverWait wait = new WebDriverWait(
				DriverManager.getDriver(),
				Duration.ofSeconds(60)
		);

		wait.pollingEvery(Duration.ofMillis(500));
		wait.ignoring(NoSuchElementException.class);

		return wait;
	}

	public static void visibilityOfElement(WebElement element) {

		getWait().until(ExpectedConditions.visibilityOf(element));
	}

	public static void clickable(WebElement element) {

		getWait().until(ExpectedConditions.elementToBeClickable(element));
	}

	public static void urlContains(String url) {

		getWait().until(ExpectedConditions.urlContains(url));
	}
}