package com.cbe.config;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "system:properties",
        "classpath:conf/general.properties",
        "classpath:conf/android.properties",
        "classpath:conf/ios.properties",
        "classpath:conf/cloud.properties"
})
public interface Configuration extends Config {

    // ========== App Installation ==========
    @Key("install.app")
    @DefaultValue("true")
    Boolean installApp();

    // ========== Server Configuration ==========
    @Key("run.ip")
    String serverIp();

    @Key("run.port")
    String serverPort();

    // ========== iOS App Configuration ==========
    @Key("app.ios.path")
    String iosAppPath();

    @Key("app.ios.appName")
    String iosAppName();

    // ========== Android App Configuration ==========
    @Key("app.android.path")
    String androidAppPath();

    @Key("app.android.appPackage")
    String androidAppPackage();

    @Key("app.android.appActivity")
    String androidAppActivity();

    // ========== LambdaTest Cloud Execution ==========
    @Key("cloud.execution")
    @DefaultValue("false")
    Boolean cloudExecution();

    @Key("lt.username")
    String lambdaTestUsername();

    @Key("lt.accesskey")
    String lambdaTestAccessKey();

    @Key("lt.app.id")
    String lambdaTestAppId();

    @Key("lt.project")
    @DefaultValue("Android Tests")
    String lambdaTestProject();

    @Key("lt.build")
    @DefaultValue("Build 1.0")
    String lambdaTestBuild();
}
