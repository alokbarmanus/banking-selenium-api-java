package com.seleniumproject.utils;

import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig;
import com.github.tomakehurst.wiremock.WireMockServer;

public class StartMockServer {

    public static void main(String[] args) throws Exception {

        WireMockServer wireMockServer = new WireMockServer(wireMockConfig().port(8089));
        wireMockServer.start();

        // All stubs defined in one place — WireMockStubs.java
        WireMockStubs.registerStubs(wireMockServer);

        System.out.println("Mock server running on http://localhost:8089");
        System.out.println("Press ENTER to stop...");
        System.in.read();
        wireMockServer.stop();
        System.out.println("Mock server stopped.");
    }
}
