package com.qa.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoginPage extends BasePage {
    private static final Logger logger = LogManager.getLogger(LoginPage.class);

    private static final By USERNAME_INPUT = By.id("input-email");
    private static final By PASSWORD_INPUT = By.id("input-password");
    private static final By LOGIN_BTN = By.xpath("//input[@value='Login']");
    private static final By FORGOT_PASSWORD_LINK = By.linkText("Forgotten Password");
    private static final By ERROR_MESSAGE = By.xpath("//div[@class='alert alert-danger']");
    private static final By REGISTER_LINK = By.linkText("Register");

    public LoginPage(WebDriver driver) {
        super(driver);
        logger.info("LoginPage initialized");
    }

    public void loginWithCredentials(String username, String password) {
        logger.info("Logging in with username: " + username);
        typeText(USERNAME_INPUT, username);
        typeText(PASSWORD_INPUT, password);
        clickElement(LOGIN_BTN);
    }

    public String getErrorMessage() {
        logger.info("Retrieving error message");
        return getText(ERROR_MESSAGE);
    }

    public boolean isErrorDisplayed() {
        logger.info("Checking if error message is displayed");
        return isElementPresent(ERROR_MESSAGE);
    }

    public void clickForgotPassword() {
        logger.info("Clicking forgot password link");
        clickElement(FORGOT_PASSWORD_LINK);
    }

    public void clickRegisterLink() {
        logger.info("Clicking register link");
        clickElement(REGISTER_LINK);
    }

    public boolean isLoginPageDisplayed() {
        logger.info("Verifying login page is displayed");
        return isElementPresent(LOGIN_BTN);
    }

    public String getPageUrl() {
        logger.info("Getting current page URL");
        return driver.getCurrentUrl();
    }
}
