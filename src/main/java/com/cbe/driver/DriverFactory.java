package com.cbe.driver;


import com.cbe.driver.manager.AndroidDriverManager;
import com.cbe.driver.manager.IOSDriverManager;
import com.cbe.exception.PlatformNotSupportedException;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;

import javax.naming.ldap.LdapReferralException;

public class DriverFactory {
    public AppiumDriver createInstance(String platform, String udid, String platformVersion, String env) {
        AppiumDriver driver;
        Platform mobilePlatform = Platform.valueOf(platform.toUpperCase());

        switch (mobilePlatform) {
            case IOS:
                driver = new IOSDriverManager().createInstance(udid, platformVersion, env);
                break;

            case ANDROID:
                driver = new AndroidDriverManager().createInstance(udid, platformVersion, env);
                break;

            default:
                throw new PlatformNotSupportedException(
                        "Platform not supported! Check if you set ios or android on the parameter.");
        }
        return driver;
    }
}
