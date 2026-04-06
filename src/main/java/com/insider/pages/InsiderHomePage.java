package com.insider.pages;

import com.insider.constants.FrameworkConstants;
import com.insider.utils.LogUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.util.LinkedHashMap;
import java.util.Map;

public class InsiderHomePage extends BasePage {

    private static final Map<String, By> MAIN_BLOCKS = new LinkedHashMap<>();

    static {
        MAIN_BLOCKS.put("Navigation bar", By.id("navigation"));
        MAIN_BLOCKS.put("Header logo", By.cssSelector(".header-logo"));
        MAIN_BLOCKS.put("Header menu", By.cssSelector(".header-menu"));
        MAIN_BLOCKS.put("Hero section", By.cssSelector("section.homepage-hero"));
        MAIN_BLOCKS.put("Footer", By.id("footer"));
    }

    @Step("Open Insider home page: {url}")
    public InsiderHomePage open(String url) {
        openPage(url);
        return this;
    }

    @Step("Verify home page is loaded")
    public InsiderHomePage verifyPageIsLoaded() {
        waitForPageLoad();
        MAIN_BLOCKS.forEach((name, locator) ->
                verifyElementPresent(locator, FrameworkConstants.WAIT_EXPLICIT, name));
        LogUtils.info("Home page loaded with all main blocks");
        return this;
    }

}
