package com.qa.automation.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.Duration;
import java.util.List;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;
    private static final Logger logger = LogManager.getLogger(BasePage.class);
    private static final int TIMEOUT = 10;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));
        this.actions = new Actions(driver);
        PageFactory.initElements(driver, this);
    }

    protected WebElement waitForElement(By locator) {
        logger.info("Waiting for element: " + locator);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void clickElement(By locator) {
        logger.info("Clicking element: " + locator);
        waitForElement(locator).click();
    }

    protected void typeText(By locator, String text) {
        logger.info("Typing text: " + text + " in element: " + locator);
        WebElement element = waitForElement(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        logger.info("Getting text from element: " + locator);
        return waitForElement(locator).getText();
    }

    protected void waitForClickable(By locator) {
        logger.info("Waiting for element to be clickable: " + locator);
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void selectDropdown(By locator, String value) {
        logger.info("Selecting dropdown value: " + value);
        Select dropdown = new Select(waitForElement(locator));
        dropdown.selectByVisibleText(value);
    }

    protected List<String> getDropdownOptions(By locator) {
        logger.info("Getting dropdown options from: " + locator);
        Select dropdown = new Select(waitForElement(locator));
        List<WebElement> options = dropdown.getOptions();
        return options.stream().map(WebElement::getText).toList();
    }

    protected boolean isElementPresent(By locator) {
        try {
            driver.findElement(locator);
            logger.info("Element found: " + locator);
            return true;
        } catch (NoSuchElementException e) {
            logger.warn("Element not found: " + locator);
            return false;
        }
    }

    protected void scrollToElement(By locator) {
        logger.info("Scrolling to element: " + locator);
        WebElement element = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    protected void hoverElement(By locator) {
        logger.info("Hovering over element: " + locator);
        actions.moveToElement(waitForElement(locator)).perform();
    }

    protected void switchToFrame(By locator) {
        logger.info("Switching to frame: " + locator);
        driver.switchTo().frame(driver.findElement(locator));
    }

    protected void switchOutOfFrame() {
        logger.info("Switching out of frame");
        driver.switchTo().defaultContent();
    }

    protected void waitForUrlContains(String urlPart) {
        logger.info("Waiting for URL to contain: " + urlPart);
        wait.until(ExpectedConditions.urlContains(urlPart));
    }

    protected String getPageTitle() {
        logger.info("Getting page title");
        return driver.getTitle();
    }

    protected String takeScreenshot(String screenshotName) {
        logger.info("Taking screenshot: " + screenshotName);
        TakesScreenshot ts = (TakesScreenshot) driver;
        return ts.getScreenshotAs(OutputType.BASE64);
    }
}
