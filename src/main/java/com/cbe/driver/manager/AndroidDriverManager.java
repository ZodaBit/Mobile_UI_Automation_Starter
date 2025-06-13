package com.cbe.driver.manager;

import com.cbe.config.Configuration;
import com.cbe.config.ConfigurationManager;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.remote.AutomationName;
import org.openqa.selenium.MutableCapabilities;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class AndroidDriverManager {

    private static final String LOCAL_APPIUM_SERVER_URL = "http://127.0.0.1:4723";

    private final Configuration config;

    public AndroidDriverManager() {
        this.config = ConfigurationManager.getConfiguration();
    }

    public AppiumDriver createInstance(String deviceName, String platformVersion, String env) {
        try {
            return "local".equals(env)
                    ? createLocalDriver(deviceName, platformVersion)
                    : createCloudDriver(deviceName, platformVersion);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create Appium driver for: " + deviceName, e);
        }
    }

    private AppiumDriver createLocalDriver(String udid, String platformVersion) throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid(udid)
                .setPlatformVersion(platformVersion)
                .setDeviceName("lo44")
                .setAutomationName(AutomationName.ANDROID_UIAUTOMATOR2)
                .setAvdReadyTimeout(Duration.ofSeconds(30))
                .setAutoGrantPermissions(true)
                .setAppActivity("flipboard.activities.LaunchActivityAlias")
                .setAppPackage("flipboard.app");

        if (Boolean.TRUE.equals(config.installApp())) {
            options.setApp(getAbsoluteAppPath(config.androidAppPath()));
        } else {
            options.setAppPackage(config.androidAppPackage())
                    .setAppActivity(config.androidAppActivity());
        }

        return new AndroidDriver(new URL(LOCAL_APPIUM_SERVER_URL), options);
    }

    private AppiumDriver createCloudDriver(String deviceName, String platformVersion) throws MalformedURLException {
        MutableCapabilities caps = new MutableCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("appium:deviceName", deviceName);
        caps.setCapability("appium:platformVersion", platformVersion);
        caps.setCapability("appium:automationName", "UiAutomator2");

        // Set either LambdaTest App ID or Sauce Labs storage reference
        caps.setCapability("appium:app", config.lambdaTestAppId() != null
                ? config.lambdaTestAppId()
                : "storage:filename=googleCalculator.apk");

        MutableCapabilities cloudOptions = new MutableCapabilities();
        cloudOptions.setCapability("username", config.lambdaTestUsername());
        cloudOptions.setCapability("accessKey", config.lambdaTestAccessKey());
        cloudOptions.setCapability("build", config.lambdaTestBuild());
        cloudOptions.setCapability("name", config.lambdaTestProject());
        cloudOptions.setCapability("deviceOrientation", "PORTRAIT");

        caps.setCapability("sauce:options", cloudOptions);

        return new AndroidDriver(
                new URL("https://ondemand.us-west-1.saucelabs.com:443/wd/hub"),
                caps
        );
    }

    private String getAbsoluteAppPath(String relativePath) {
        return new File(relativePath).getAbsolutePath();
    }
}
