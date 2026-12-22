package com.seleniumproject.api;

import java.io.File;

import org.testng.Assert;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class TransferApiTestWithToken {

    // @BeforeClass
    public void setup() {

        RestAssured.baseURI = "http://localhost:8081";// real API (Spring Boot) port 8081
        // RestAssured.baseURI = "http://localhost:8089";// Start mock server port 8089
        // Step 1: Login and get token
        File jsonBody = new File("src/test/resources/__files/mockjson/api_login_credentials.json");
        String token = RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body(jsonBody)
                .when()
                .post("/api/auth/login")
                .then()
                .extract().response()
                .jsonPath().getString("token");
        // Step 2: Set token for all requests
        RestAssured.requestSpecification = RestAssured.given()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json");
    }

    // @Test
    public void successfulMoneyTransferTest() {
        File jsonBody = new File("src/test/resources/__files/mockjson/api_transfers_money.json");
        Response response = RestAssured
                .given().body(jsonBody)
                .when()
                .post("/api/transfer")
                .then().extract().response();
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("status"), "success");
        Assert.assertEquals(response.jsonPath().getString("message"), "Transfer completed");
    }

    // @Test
    public void unsuccessfulMoneyTransferTest() {
        File jsonBody = new File("src/test/resources/__files/mockjson/api_transfers_INVALID.json");
        Response response = RestAssured.given().body(jsonBody)
                .when().post("/api/transfer")
                .then().extract().response();
        Assert.assertEquals(response.getStatusCode(), 400);
        Assert.assertEquals(response.jsonPath().getString("status"), "error");
        Assert.assertEquals(response.jsonPath().getString("message"), "Insufficient funds");
    }
}
