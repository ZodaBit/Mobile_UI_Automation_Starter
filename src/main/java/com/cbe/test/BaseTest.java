package com.cbe.test;

import com.cbe.driver.DriverFactory;
import io.appium.java_client.AppiumDriver;
import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;

public class BaseTest {

    protected AppiumDriver driver;
    private boolean isSauceLabsExecution;
    private String deviceId;

    /**
     * Sets up the Appium driver instance before the test class runs.
     */
    @BeforeClass(alwaysRun = true)
    @Parameters({"platform", "udid", "platformVersion", "env"})
    public void setUp(String platform, String udid, String platformVersion, String env) throws IOException {
        this.driver = new DriverFactory().createInstance(platform, udid, platformVersion, env);
        this.isSauceLabsExecution = env != null && env.equalsIgnoreCase("cloud");
        this.deviceId = udid;
    }

    /**
     * Executes after each test method to capture test result and attach screenshot if needed.
     */
    @AfterMethod(alwaysRun = true)
    public void afterEachTest(ITestResult result) {
        reportTestStatus(result);
    }

    /**
     * Tears down the Appium driver instance after all tests in the class have run.
     */
    @AfterClass(alwaysRun = true)
    public synchronized void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Captures screenshot on test failure and updates status to Sauce Labs if applicable.
     */
    private void reportTestStatus(ITestResult result) {
        if (driver != null && !result.isSuccess()) {
            captureScreenshot(result.getName());
        }

        if (driver != null && isSauceLabsExecution) {
            String status = result.isSuccess() ? "passed" : "failed";
            try {
                driver.executeScript("sauce:job-result=" + status);
            } catch (Exception e) {
                System.err.println("Failed to update Sauce Labs status: " + e.getMessage());
            }
        }
    }

    /**
     * Captures a screenshot and attaches it to Allure report.
     */
    private void captureScreenshot(String testName) {
        try {
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            byte[] fileContent = FileUtils.readFileToByteArray(screenshot);
            Allure.addAttachment("Screenshot - " + testName, new ByteArrayInputStream(fileContent));
        } catch (IOException e) {
            System.err.println("Error capturing screenshot for " + testName + ": " + e.getMessage());
        }
    }

    /**
     * Returns the current Appium driver instance.
     */
    protected AppiumDriver getDriver() {
        return driver;
    }
}
