package com.insider.pages;

import com.insider.constants.FrameworkConstants;
import com.insider.driver.DriverManager;
import com.insider.utils.BrowserUtils;
import com.insider.utils.LogUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {

    protected WebDriver getDriver() {
        return DriverManager.getDriver();
    }

    protected WebDriverWait getWait(int timeoutSeconds) {
        return new WebDriverWait(getDriver(), Duration.ofSeconds(timeoutSeconds));
    }

    protected void waitForPageLoad() {
        BrowserUtils.waitForPageLoaded();
    }

    /**
     * Common entry point for any page: navigates, waits and dismisses the cookie banner.
     * Subclasses simply call this from their typed {@code open(url)} method.
     */
    @Step("Open page: {url}")
    protected final void openPage(String url) {
        navigateToUrl(url);
        acceptCookiesIfPresent();
    }

    @Step("Navigate to URL: {url}")
    protected void navigateToUrl(String url) {
        BrowserUtils.openWebsite(url);
        waitForPageLoad();
        LogUtils.info("Navigated to: " + url);
    }

    /**
     * Verifies that the current URL contains the given fragment.
     */
    @Step("Verify current URL contains: {fragment}")
    protected void verifyUrlContains(String fragment) {
        String currentUrl = BrowserUtils.getCurrentUrl();
        BrowserUtils.verifyContains(currentUrl, fragment,
                "URL does not contain '" + fragment + "'. Actual: " + currentUrl);
    }

    @Step("Click element: {by}")
    protected void click(By by) {
        BrowserUtils.clickElement(by);
    }

    @Step("Click element with JavaScript: {by}")
    protected void clickWithJs(By by) {
        BrowserUtils.clickElementWithJs(by);
    }

    protected String getText(By by) {
        return BrowserUtils.getTextElement(by);
    }

    protected boolean isElementVisible(By by, int timeout) {
        return BrowserUtils.isElementVisible(by, timeout);
    }

    protected WebElement waitForElementVisible(By by, int timeout) {
        return BrowserUtils.waitForElementVisible(by, timeout);
    }

    protected WebElement waitForElementClickable(By by, long timeout) {
        return BrowserUtils.waitForElementClickable(by, timeout);
    }

    protected void scrollToElement(By by) {
        BrowserUtils.scrollToElementAtTop(by);
    }

    protected void verifyElementPresent(By by, int timeout, String elementName) {
        BrowserUtils.verifyElementPresent(by, timeout, elementName + " is not present");
    }

    protected void acceptCookiesIfPresent() {
        try {
            By cookieAcceptBtn = By.id(FrameworkConstants.COOKIE_ACCEPT_BTN_ID);
            if (isElementVisible(cookieAcceptBtn, FrameworkConstants.WAIT_DEFAULT)) {
                click(cookieAcceptBtn);
                LogUtils.info("Cookies accepted");
                BrowserUtils.sleep(1);
            }
        } catch (Exception e) {
            LogUtils.info("No cookie banner found or already accepted");
        }
    }

}
