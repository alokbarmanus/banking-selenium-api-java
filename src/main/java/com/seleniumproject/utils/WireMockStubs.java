package com.seleniumproject.utils;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.containing;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.options;
import static com.github.tomakehurst.wiremock.client.WireMock.post;
import static com.github.tomakehurst.wiremock.client.WireMock.urlEqualTo;
import static com.github.tomakehurst.wiremock.client.WireMock.urlMatching;

import com.github.tomakehurst.wiremock.WireMockServer;

public class WireMockStubs {

    public static void registerStubs(WireMockServer server) {

        // OPTIONS preflight
        server.stubFor(
                options(urlEqualTo("/api/auth/login"))
                        .willReturn(aResponse()
                                .withStatus(200)
                                .withHeader("Access-Control-Allow-Origin", "*")
                                .withHeader("Access-Control-Allow-Methods", "POST, OPTIONS")
                                .withHeader("Access-Control-Allow-Headers", "Content-Type")));

        // Correct credentials → success
        server.stubFor(
                post(urlEqualTo("/api/auth/login"))
                        .withRequestBody(containing("admin123"))
                        .atPriority(1)
                        .willReturn(aResponse()
                                .withStatus(200)
                                .withHeader("Content-Type", "application/json")
                                .withHeader("Access-Control-Allow-Origin", "*")
                                .withBody("{ \"status\": \"success\", \"username\": \"Admin\" }")));

        // Wrong credentials → failure
        server.stubFor(
                post(urlEqualTo("/api/auth/login"))
                        .atPriority(5)
                        .willReturn(aResponse()
                                .withStatus(401)
                                .withHeader("Content-Type", "application/json")
                                .withHeader("Access-Control-Allow-Origin", "*")
                                .withBody("{ \"status\": \"error\", \"message\": \"Invalid credentials\" }")));

        // OPTIONS preflight for account summary and transfer
        server.stubFor(
                options(urlMatching("/api/.*"))
                        .willReturn(aResponse()
                                .withStatus(200)
                                .withHeader("Access-Control-Allow-Origin", "*")
                                .withHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS")
                                .withHeader("Access-Control-Allow-Headers", "Content-Type")));

        // Account summary
        server.stubFor(
                get(urlEqualTo("/api/accounts/summary"))
                        .willReturn(aResponse()
                                .withStatus(200)
                                .withHeader("Content-Type", "application/json")
                                .withHeader("Access-Control-Allow-Origin", "*")
                                .withBody("{ \"accountNumber\": \"ACC-00123456\", \"balance\": \"5,250.00\" }")));

        // Transfer failure — toAccount is INVALID
        server.stubFor(
                post(urlEqualTo("/api/transfer"))
                        .withRequestBody(containing("INVALID"))
                        .atPriority(1)
                        .willReturn(aResponse()
                                .withStatus(400)
                                .withHeader("Content-Type", "application/json")
                                .withHeader("Access-Control-Allow-Origin", "*")
                                .withBody("{ \"status\": \"error\", \"message\": \"Insufficient funds\" }")));

        // Transfer success — any other request
        server.stubFor(
                post(urlEqualTo("/api/transfer"))
                        .atPriority(5)
                        .willReturn(aResponse()
                                .withStatus(200)
                                .withHeader("Content-Type", "application/json")
                                .withHeader("Access-Control-Allow-Origin", "*")
                                .withBody("{ \"status\": \"success\", \"message\": \"Transfer completed\" }")));

        // 200 — any other request (no auth header or valid)
        server.stubFor(
                get(urlEqualTo("/api/transactions"))
                        .atPriority(5)
                        .willReturn(aResponse()
                                .withStatus(200)
                                .withHeader("Content-Type", "application/json")
                                .withHeader("Access-Control-Allow-Origin", "*")
                                .withBodyFile("mockjson/transactions.json")));

        // 401 — request contains header "Authorization: invalid"
        server.stubFor(
                get(urlEqualTo("/api/transactions"))
                        .withHeader("Authorization", containing("invalid"))
                        .atPriority(1)
                        .willReturn(aResponse()
                                .withStatus(401)
                                .withHeader("Content-Type", "application/json")
                                .withHeader("Access-Control-Allow-Origin", "*")
                                .withBody("{\"status\": \"error\", \"message\": \"Unauthorized\"}")));
    }
}
