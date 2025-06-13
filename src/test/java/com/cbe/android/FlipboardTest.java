package com.cbe.android;

import com.cbe.page_action.Android.flipboardActions;
import com.cbe.test.BaseTest;
import org.testng.annotations.Test;

public class FlipboardTest extends BaseTest {

    @Test
    public void testCalculatorOperations() {
        flipboardActions flipboardActions = new flipboardActions(getDriver());
        flipboardActions.ClickGetStarted();
        flipboardActions.selectTopics();
        flipboardActions.typeSearchAndHitEnterKey();
    }



}
