package com.insider.tests;

import com.insider.annotations.FrameworkAnnotation;
import com.insider.common.BaseTest;
import com.insider.constants.FrameworkConstants;
import com.insider.enums.AuthorType;
import com.insider.enums.CategoryType;
import com.insider.pages.CareersPage;
import com.insider.pages.InsiderHomePage;
import com.insider.pages.QualityAssurancePage;
import com.insider.utils.LogUtils;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class InsiderTest extends BaseTest {

    @DataProvider(name = "qaJobData")
    public Object[][] qaJobData() {
        return new Object[][]{
                {
                        FrameworkConstants.QA_TEAM_NAME,
                        FrameworkConstants.QA_EXPECTED_DEPARTMENT,
                        FrameworkConstants.QA_EXPECTED_LOCATION
                }
        };
    }

    @Test(dataProvider = "qaJobData",
            description = "E2E: Verify home page, navigate to QA jobs, validate job details, and verify Apply redirects to Lever")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Full E2E flow: Home page > Careers > See all teams > QA jobs > Verify details > Apply > Lever redirect")
    @FrameworkAnnotation(author = {AuthorType.TESTER}, category = {CategoryType.SMOKE, CategoryType.REGRESSION})
    public void testInsiderQualityAssuranceJobsE2E(String teamName, String expectedDepartment, String expectedLocation) {

        LogUtils.info("=== Step 1: Verify Insider Home Page ===");
        new InsiderHomePage()
                .open(FrameworkConstants.HOME_URL)
                .verifyPageIsLoaded();

        LogUtils.info("=== Step 2: Careers > See all teams > " + teamName + " ===");
        CareersPage careersPage = new CareersPage()
                .open(FrameworkConstants.CAREERS_URL)
                .verifyPageIsLoaded()
                .clickSeeAllTeams();

        QualityAssurancePage qaPage = careersPage.selectTeam(teamName)
                .verifyPageIsLoaded()
                .verifyJobListingsPresent();

        LogUtils.info("=== Step 3: Verify job details ===");
        qaPage.verifyJobDetails(teamName, expectedDepartment, expectedLocation);

        LogUtils.info("=== Step 4: Click Apply > Lever redirect ===");
        qaPage.clickApplyAndVerifyRedirect();

        LogUtils.info("=== E2E Test Completed Successfully ===");
    }

}
