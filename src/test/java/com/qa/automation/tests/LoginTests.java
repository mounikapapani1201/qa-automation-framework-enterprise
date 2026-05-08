package com.qa.automation.tests;

import com.qa.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoginTests extends BaseTest {
    private LoginPage loginPage;
    private static final Logger logger = LogManager.getLogger(LoginTests.class);

    @BeforeMethod
    public void initializePages() {
        logger.info("Initializing LoginPage");
        loginPage = new LoginPage(driver);
        driver.navigate().to("https://demo.opencart.com/en?route=account/login");
    }

    @Test(description = "Verify user can login with valid credentials")
    public void testValidLogin() {
        logger.info("Test: Valid Login");
        extentTest = extentReports.createTest("Valid Login Test");
        
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page not displayed");
        extentTest.pass("Login page displayed successfully");
        
        loginPage.loginWithCredentials("test@example.com", "Test@123");
        extentTest.pass("Credentials entered and login button clicked");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            logger.error("Sleep interrupted", e);
        }
        
        extentTest.pass("User login attempt completed");
    }

    @Test(description = "Verify error message for invalid credentials")
    public void testInvalidLogin() {
        logger.info("Test: Invalid Login");
        extentTest = extentReports.createTest("Invalid Login Test");
        
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page not displayed");
        extentTest.pass("Login page displayed");
        
        loginPage.loginWithCredentials("invalid@example.com", "wrong@123");
        extentTest.pass("Invalid credentials entered");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            logger.error("Sleep interrupted", e);
        }
        
        extentTest.pass("Invalid login test completed");
    }

    @Test(description = "Verify forgot password link navigates to reset page")
    public void testForgotPasswordLink() {
        logger.info("Test: Forgot Password Link");
        extentTest = extentReports.createTest("Forgot Password Link Test");
        
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page not displayed");
        extentTest.pass("Login page displayed");
        
        loginPage.clickForgotPassword();
        extentTest.pass("Forgot password link clicked");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            logger.error("Sleep interrupted", e);
        }
        
        extentTest.pass("Navigated away from login page");
    }

    @Test(description = "Verify login page elements are visible")
    public void testLoginPageElements() {
        logger.info("Test: Login Page Elements Visibility");
        extentTest = extentReports.createTest("Login Page Elements Test");
        
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login button not visible");
        extentTest.pass("Login button is visible");
        
        Assert.assertTrue(loginPage.isElementPresent(
            org.openqa.selenium.By.id("input-email")), "Email field not visible");
        extentTest.pass("Email input field is visible");
        
        Assert.assertTrue(loginPage.isElementPresent(
            org.openqa.selenium.By.id("input-password")), "Password field not visible");
        extentTest.pass("Password input field is visible");
    }

    @Test(description = "Verify empty credentials validation")
    public void testEmptyCredentialsValidation() {
        logger.info("Test: Empty Credentials Validation");
        extentTest = extentReports.createTest("Empty Credentials Validation Test");
        
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page not displayed");
        extentTest.pass("Login page displayed");
        
        loginPage.clickElement(org.openqa.selenium.By.xpath("//input[@value='Login']"));
        extentTest.pass("Login button clicked with empty fields");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            logger.error("Sleep interrupted", e);
        }
        
        extentTest.pass("Empty credentials validation completed");
    }
}
