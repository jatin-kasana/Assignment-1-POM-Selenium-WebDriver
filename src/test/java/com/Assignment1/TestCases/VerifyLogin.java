package com.Assignment1.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.Assignment1.LoginAutomationPraticeTest;
import com.Utilities.Helper;

import library.Reusability;

public class VerifyLogin {
	public WebDriver driver;
	
	@Test
	public void CheckValidUser() {
		WebDriver driver = Helper.startBrowser("Chrome", "https://practicetestautomation.com/practice-test-login/");
		
		Reusability.capturedScreenShot(driver, "Step 1. Login To EasyCalculation Application");
		LoginAutomationPraticeTest loginPageEasyCal = PageFactory.initElements(driver, LoginAutomationPraticeTest.class);
		loginPageEasyCal.login_Easy("student", "Password123");
		
		Reusability.capturedScreenShot(driver, "Step 2. Logout of the EasyCalculation Application");
	}
	
}
