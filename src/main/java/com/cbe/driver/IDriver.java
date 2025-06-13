package com.cbe.driver;

import com.cbe.config.Configuration;
import com.cbe.config.ConfigurationManager;
import io.appium.java_client.AppiumDriver;

public interface IDriver {
    AppiumDriver createInstance(String udid,String platformVersion);

    default String gridUrl(){
        Configuration configuration= ConfigurationManager.getConfiguration();
        return String.format("http://%s:%s/wd/hub",configuration.serverIp(),configuration.serverPort());
    }
}
