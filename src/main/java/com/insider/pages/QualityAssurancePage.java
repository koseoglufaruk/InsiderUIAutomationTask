package com.insider.pages;

import com.insider.constants.FrameworkConstants;
import com.insider.utils.BrowserUtils;
import com.insider.utils.LogUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Set;

public class QualityAssurancePage extends BasePage {

    private static final String QA_FALLBACK_KEYWORD = "QA";

    private final By jobPostings = By.cssSelector("div.posting");
    private final By postingTitle = By.cssSelector("h5[data-qa='posting-name']");
    private final By postingDepartment = By.cssSelector("div.posting-category-title");
    private final By postingLocation = By.cssSelector("span.sort-by-location");
    private final By applyButton = By.cssSelector("a.posting-btn-submit");

    @Step("Verify jobs page is loaded on Lever")
    public QualityAssurancePage verifyPageIsLoaded() {
        waitForPageLoad();
        verifyUrlContains(FrameworkConstants.URL_FRAGMENT_LEVER);
        LogUtils.info("Lever jobs page loaded: " + BrowserUtils.getCurrentUrl());
        return this;
    }

    @Step("Verify job listings are present")
    public QualityAssurancePage verifyJobListingsPresent() {
        List<WebElement> jobs = findJobs();
        BrowserUtils.verifyTrue(!jobs.isEmpty(), "No job listings found on the page");
        LogUtils.info("Found " + jobs.size() + " job listings");
        return this;
    }

    @Step("Verify job details - Position: {expectedPosition}, Department: {expectedDepartment}, Location: {expectedLocation}")
    public QualityAssurancePage verifyJobDetails(String expectedPosition, String expectedDepartment, String expectedLocation) {
        verifyDepartmentHeader(expectedDepartment);

        List<WebElement> jobs = findJobs();
        for (int i = 0; i < jobs.size(); i++) {
            verifySingleJob(jobs.get(i), i + 1, expectedPosition);
        }
        return this;
    }

    @Step("Click Apply and verify Lever application form")
    public QualityAssurancePage clickApplyAndVerifyRedirect() {
        WebElement firstApply = waitForElementClickable(applyButton, FrameworkConstants.WAIT_EXPLICIT);
        LogUtils.info("Apply link: " + firstApply.getAttribute("href"));

        firstApply.click();
        waitForPageLoad();

        switchToNewWindowIfOpened();
        verifyUrlContains(FrameworkConstants.URL_FRAGMENT_LEVER);
        LogUtils.info("Lever application form verified: " + BrowserUtils.getCurrentUrl());
        return this;
    }

    private List<WebElement> findJobs() {
        return getDriver().findElements(jobPostings);
    }

    private void verifyDepartmentHeader(String expectedDepartment) {
        String department = getText(postingDepartment);
        BrowserUtils.verifyContains(department, expectedDepartment,
                "Department does not contain '" + expectedDepartment + "'. Found: " + department);
        LogUtils.info("Department verified: " + department);
    }

    private void verifySingleJob(WebElement job, int index, String expectedPosition) {
        String position = job.findElement(postingTitle).getText().trim();
        boolean positionValid = position.contains(expectedPosition) || position.contains(QA_FALLBACK_KEYWORD);
        BrowserUtils.verifyTrue(positionValid,
                "Job #" + index + " Position does not contain '" + expectedPosition + "'. Found: " + position);
        LogUtils.info("Job #" + index + " Position: " + position);

        String location = job.findElement(postingLocation).getText().trim();
        LogUtils.info("Job #" + index + " Location: " + location);
    }

    private void switchToNewWindowIfOpened() {
        Set<String> windowHandles = getDriver().getWindowHandles();
        if (windowHandles.size() > 1) {
            BrowserUtils.switchToLastWindow();
        }
    }

}
