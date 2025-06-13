package com.cbe.pagecomponent.Android.onboarding;

public class OnboardingPage {
    private OnboardingPage() {
        // Prevent instantiation
    }

    public static final String TITLE_OPEN_ACCOUNT = "//android.widget.TextView[@text='Open New Account']";
    public static final String DESC_OPEN_ACCOUNT = "//android.widget.TextView[@text='You can open a new bank account.']";

    public static final String TITLE_MOBILE_BANKING = "//android.widget.TextView[@text='Mobile Banking']";
    public static final String DESC_MOBILE_BANKING = "//android.widget.TextView[@text='Manage your accounts, pay merchants, and transfer money.']";

    public static final String TITLE_SEND_REQUEST_CHAT = "//android.widget.TextView[@text='Send, Request & Chat']";
    public static final String DESC_SEND_REQUEST_CHAT = "//android.widget.TextView[@text='Chat, send, and request money from friends and family.']";

    public static final String TITLE_PAY_MERCHANTS = "//android.widget.TextView[@text='Pay Merchants']";
    public static final String DESC_PAY_MERCHANTS = "//android.widget.TextView[@text='Shop and pay bills directly.']";
}
