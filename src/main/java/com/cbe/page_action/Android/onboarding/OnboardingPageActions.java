package com.cbe.page_action.Android.onboarding;

import com.cbe.page_action.common.CommonWaitElement;
import com.cbe.pagecomponent.Android.onboarding.OnboardingPage;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.WithTimeout;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.time.temporal.ChronoUnit;

public class OnboardingPageActions {

    private final AppiumDriver driver;
    public OnboardingPageActions(AppiumDriver driver ){
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(xpath = OnboardingPage.TITLE_OPEN_ACCOUNT)
    @WithTimeout(time = 10, chronoUnit = ChronoUnit.SECONDS)
    private WebElement titleOpenAccount;

    @AndroidFindBy(xpath = OnboardingPage.DESC_OPEN_ACCOUNT)
    @WithTimeout(time=10,chronoUnit =ChronoUnit.SECONDS)
    private WebElement descOpenAccount;

    public String getTitleOpenAccount(){
        CommonWaitElement.waitForTextToBePresent(titleOpenAccount,titleOpenAccount.getText(),10,driver);
        return titleOpenAccount.getText();
    }

    public String getDescOpenAccount(){
        CommonWaitElement.waitForTextToBePresent(descOpenAccount,descOpenAccount.getText(),10,driver);
        return descOpenAccount.getText();
    }

}
