package com.cbe.driver.manager;

import com.cbe.config.Configuration;
import com.cbe.config.ConfigurationManager;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.remote.AutomationName;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.MutableCapabilities;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

public class IOSDriverManager {

    private static final Logger logger = LogManager.getLogger(IOSDriverManager.class);
    private static final String LOCAL_APPIUM_SERVER_URL = "http://127.0.0.1:4723";

    private final Configuration config;

    public IOSDriverManager() {
        this.config = ConfigurationManager.getConfiguration();
    }

    public AppiumDriver createInstance(String deviceName, String platformVersion, String env) {
        try {
            return "local".equalsIgnoreCase(env)
                    ? createLocalDriver(deviceName, platformVersion)
                    : createCloudDriver(deviceName, platformVersion);
        } catch (Exception e) {
            logger.error("Failed to create Appium iOS driver for: {}", deviceName, e);
            throw new RuntimeException("Failed to create iOS driver for: " + deviceName, e);
        }
    }

    private AppiumDriver createLocalDriver(String udid, String platformVersion) throws MalformedURLException {
        XCUITestOptions options = new XCUITestOptions()
                .setUdid(udid)
                .setPlatformVersion(platformVersion)
                .setDeviceName("iPhone Simulator")
                .setAutomationName(AutomationName.IOS_XCUI_TEST)
                .setAutoAcceptAlerts(true);

        if (Boolean.TRUE.equals(config.installApp())) {
            options.setApp(getAbsoluteAppPath(config.iosAppPath()));
        } else {
            options.setBundleId(config.iosAppName());
        }

        return new IOSDriver(new URL(LOCAL_APPIUM_SERVER_URL), options);
    }

    private AppiumDriver createCloudDriver(String deviceName, String platformVersion) throws MalformedURLException {
        MutableCapabilities caps = new MutableCapabilities();
        caps.setCapability("platformName", "iOS");
        caps.setCapability("appium:deviceName", deviceName);
        caps.setCapability("appium:platformVersion", platformVersion);
        caps.setCapability("appium:automationName", "XCUITest");

        // Use LambdaTest App ID or fallback
        caps.setCapability("appium:app", config.lambdaTestAppId() != null
                ? config.lambdaTestAppId()
                : "storage:filename=FasTip.app");

        MutableCapabilities sauceOptions = new MutableCapabilities();
        sauceOptions.setCapability("username", config.lambdaTestUsername());
        sauceOptions.setCapability("accessKey", config.lambdaTestAccessKey());
        sauceOptions.setCapability("build", config.lambdaTestBuild());
        sauceOptions.setCapability("name", config.lambdaTestProject());
        sauceOptions.setCapability("deviceOrientation", "PORTRAIT");

        caps.setCapability("sauce:options", sauceOptions);

        return new IOSDriver(
                new URL("https://ondemand.us-west-1.saucelabs.com:443/wd/hub"),
                caps
        );
    }

    private String getAbsoluteAppPath(String relativePath) {
        return new File(relativePath).getAbsolutePath();
    }
}
