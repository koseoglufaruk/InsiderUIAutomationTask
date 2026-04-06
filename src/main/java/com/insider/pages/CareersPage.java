package com.insider.pages;

import com.insider.constants.FrameworkConstants;
import com.insider.utils.BrowserUtils;
import com.insider.utils.LogUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CareersPage extends BasePage {

    private static final String TEAM_LINK_CSS_TEMPLATE =
            ".insiderone-icon-cards-grid-item a.insiderone-icon-cards-grid-item-btn[href*='%s']";

    private final By seeAllTeamsButton = By.cssSelector("a.see-more");
    private final By openRolesSection = By.id("open-roles");

    @Step("Open Careers page: {url}")
    public CareersPage open(String url) {
        openPage(url);
        return this;
    }

    @Step("Verify Careers page is loaded")
    public CareersPage verifyPageIsLoaded() {
        waitForPageLoad();
        verifyUrlContains(FrameworkConstants.URL_FRAGMENT_CAREERS);
        LogUtils.info("Careers page loaded");
        return this;
    }

    @Step("Click 'See all teams'")
    public CareersPage clickSeeAllTeams() {
        scrollToElement(openRolesSection);
        waitForElementClickable(seeAllTeamsButton, FrameworkConstants.WAIT_EXPLICIT);
        clickWithJs(seeAllTeamsButton);
        LogUtils.info("Clicked 'See all teams'");
        return this;
    }

    @Step("Select team: {teamName}")
    public QualityAssurancePage selectTeam(String teamName) {
        By teamLink = By.cssSelector(String.format(TEAM_LINK_CSS_TEMPLATE, teamName.replace(" ", "%20")));
        BrowserUtils.scrollToElementAtBottom(teamLink);
        click(teamLink);
        waitForPageLoad();
        LogUtils.info("Selected team: " + teamName);
        return new QualityAssurancePage();
    }

}
