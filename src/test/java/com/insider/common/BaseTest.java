package com.insider.common;

import com.insider.constants.FrameworkConstants;
import com.insider.driver.DriverManager;
import com.insider.driver.TargetFactory;
import com.insider.helpers.PropertiesHelpers;
import com.insider.listeners.TestListener;
import com.insider.utils.BrowserUtils;
import com.insider.utils.LogUtils;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Locale;

@Listeners({TestListener.class})
public class BaseTest {

    static {
        Locale.setDefault(Locale.ENGLISH);
    }

    @BeforeSuite(alwaysRun = true)
    public void cleanArtifacts() {
        String[] artifactDirs = {
                "allure-results",
                "reports",
                "ExportData"
        };
        for (String dir : artifactDirs) {
            File folder = new File(dir);
            if (folder.exists()) {
                try {
                    FileUtils.deleteDirectory(folder);
                    LogUtils.info("Cleaned artifact directory: " + dir);
                } catch (IOException e) {
                    LogUtils.warn("Could not clean directory: " + dir + " - " + e.getMessage());
                }
            }
        }
    }

    @Parameters("BROWSER")
    @BeforeMethod
    public void createDriver(@Optional("chrome") String browser) {
        WebDriver driver = ThreadGuard.protect(new TargetFactory().createInstance(browser));
        DriverManager.setDriver(driver);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(FrameworkConstants.WAIT_IMPLICIT));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(FrameworkConstants.WAIT_PAGE_LOADED));
        LogUtils.info("Browser started: " + browser.toUpperCase());
    }

    @AfterMethod(alwaysRun = true)
    public void closeDriver() {
        BrowserUtils.stopSoftAssertAll();
        DriverManager.quit();
    }

    public WebDriver createBrowser(@Optional("chrome") String browser) {
        PropertiesHelpers.loadAllFiles();
        WebDriver driver = ThreadGuard.protect(new TargetFactory().createInstance(browser));
        driver.manage().window().maximize();
        DriverManager.setDriver(driver);
        return DriverManager.getDriver();
    }

}
