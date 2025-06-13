package com.cbe.android;

import com.cbe.page_action.Android.onboarding.OnboardingPageActions;
import com.cbe.test.BaseTest;
import org.testng.annotations.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class OnBoardingTest extends BaseTest {

   @Test
    public void testCalculatorOperations() {
        OnboardingPageActions onboardingActions = new OnboardingPageActions(getDriver());
        assertThat(onboardingActions.getTitleOpenAccount()).isEqualTo("Open New Account");
        assertThat(onboardingActions.getDescOpenAccount()).isEqualTo("You can open a new bank account.");
    }
}
