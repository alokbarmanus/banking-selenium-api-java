package com.seleniumproject.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeSuite;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import com.seleniumproject.utils.MockConfig;
import com.seleniumproject.utils.WireMockStubs;

public class BaseTest {

    protected WebDriver driver;
    private static WireMockServer wireMockServer;

    @BeforeSuite
    public void startMockServer() {
        if (MockConfig.isUseMock()) {
            wireMockServer = new WireMockServer(
                WireMockConfiguration.wireMockConfig().port(MockConfig.getMockPort()));
            wireMockServer.start();
            WireMockStubs.registerStubs(wireMockServer);
            System.out.println("Mock server started on port " + MockConfig.getMockPort());
        }
    }

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.get(MockConfig.getAppUrl());
        driver.manage().window().maximize();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null)
            driver.quit();
    }

    @AfterSuite
    public void stopMockServer() {
        if (wireMockServer != null && wireMockServer.isRunning()) {
            wireMockServer.stop();
            System.out.println("Mock server stopped.");
        }
    }
}
