package com.seleniumproject.base;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import com.seleniumproject.utils.MockConfig;
import com.seleniumproject.utils.WireMockStubs;

import io.restassured.RestAssured;

public class ApiBaseTest {

    private static WireMockServer wireMockServer;

    @BeforeSuite
    public void startMockServer() {
        wireMockServer = new WireMockServer(
                WireMockConfiguration.wireMockConfig().port(MockConfig.getMockPort()));
        wireMockServer.start();
        WireMockStubs.registerStubs(wireMockServer);
        System.out.println("API Suite: Mock server started on port " + MockConfig.getMockPort());
    }

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "http://localhost:8089"; // mock
        // RestAssured.baseURI = "http://localhost:8081"; // real API
    }

    @AfterSuite
    public void stopMockServer() {
        if (wireMockServer != null && wireMockServer.isRunning()) {
            wireMockServer.stop();
            System.out.println("API Suite: Mock server stopped.");
        }
    }
}
