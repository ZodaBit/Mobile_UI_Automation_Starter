package com.cbe.page_action.common;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CommonWaitElement {

    public static void waitForElementToBeClickable(WebElement locator, int timeoutInSeconds, AppiumDriver driver){
        new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
                .until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static void waitForTextToBePresent(WebElement locator, String text, int timeoutInSeconds, AppiumDriver driver) {
        new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
                .until(ExpectedConditions.textToBePresentInElement(locator, text));
    }

    public static void waitForElementToBeVisible(WebElement locator, int timeoutInSeconds, AppiumDriver driver) {
        new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
                .until(ExpectedConditions.visibilityOf(locator));
    }
}
