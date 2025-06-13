package com.cbe.page_action.Android;

import com.cbe.page_action.common.CommonWaitElement;
import com.cbe.pagecomponent.Android.onboarding.OnboardingPage;
import com.cbe.pagecomponent.flipboard.Home;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.WithTimeout;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.support.PageFactory;

import java.time.temporal.ChronoUnit;

public class flipboardActions {

    private final AppiumDriver driver;
    public flipboardActions(AppiumDriver driver ){
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(id = Home.GET_STARTED)
    @WithTimeout(time = 10, chronoUnit = ChronoUnit.SECONDS)
    private WebElement getStartedButton;

    @AndroidFindBy(xpath = Home.NEWS_BUTTON)
    @WithTimeout(time=10,chronoUnit =ChronoUnit.SECONDS)
    private WebElement newsButton;

    @AndroidFindBy(xpath = Home.POLITICS_BUTTON)
    @WithTimeout(time=10,chronoUnit =ChronoUnit.SECONDS)
    private WebElement politicsButton;

    @AndroidFindBy(xpath = Home.TRAVEL_BUTTON)
    @WithTimeout(time=10,chronoUnit =ChronoUnit.SECONDS)
    private WebElement travelButton;

    @AndroidFindBy(id = Home.CONTINUE_BUTTON)
    @WithTimeout(time=10,chronoUnit =ChronoUnit.SECONDS)
    private WebElement continueButton;

    @AndroidFindBy(id = Home.SKIP_BUTTON)
    @WithTimeout(time=10,chronoUnit =ChronoUnit.SECONDS)
    private WebElement skipButton;

    @AndroidFindBy(xpath = Home.SEARCH_BUTTON)
    @WithTimeout(time=10,chronoUnit =ChronoUnit.SECONDS)
    private WebElement searchButton;

    @AndroidFindBy(id = Home.SEARCH_TEXTBOX)
    @WithTimeout(time=10,chronoUnit =ChronoUnit.SECONDS)
    private WebElement searchTextBox;

    @AndroidFindBy(id = Home.SEARCH_INBOX_TEXTBOX)
    @WithTimeout(time=10,chronoUnit =ChronoUnit.SECONDS)
    private WebElement searchInputText;


    public void ClickGetStarted(){
        CommonWaitElement.waitForElementToBeClickable(getStartedButton,10,driver);
        getStartedButton.click();
    }

    public void selectTopics(){
        CommonWaitElement.waitForElementToBeClickable(newsButton,10,driver);
        newsButton.click();
        CommonWaitElement.waitForElementToBeClickable(politicsButton,10,driver);
        politicsButton.click();
        CommonWaitElement.waitForElementToBeClickable(travelButton,10,driver);
        travelButton.click();
        CommonWaitElement.waitForElementToBeClickable(continueButton,10,driver);
        continueButton.click();
        CommonWaitElement.waitForElementToBeClickable(skipButton,10,driver);
        skipButton.click();
        CommonWaitElement.waitForElementToBeClickable(searchButton,10,driver);
        searchButton.click();
    }

    public void  typeSearchAndHitEnterKey(){
        CommonWaitElement.waitForElementToBeVisible(searchTextBox,10,driver);
        searchTextBox.click();
        CommonWaitElement.waitForElementToBeVisible(searchInputText,10,driver);
        searchInputText.sendKeys("Automation is Done");

        String platformName=driver.getCapabilities().getCapability(CapabilityType.PLATFORM_NAME).toString();
        if(platformName.equalsIgnoreCase("android")){
            searchInputText.sendKeys(Keys.ENTER);
        }
        else if(platformName.equalsIgnoreCase("ios")){
           searchInputText.sendKeys("\n");
        }else {
            throw new RuntimeException("Unsupported platform: " + platformName);
        }
    }
}
