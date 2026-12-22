package com.seleniumproject.api;

import java.io.File;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.seleniumproject.base.ApiBaseTest;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class TransferApiTest extends ApiBaseTest {

    @Test
    public void successfulMoneyTransferTest() {
        File jsonBody = new File("src/test/resources/__files/mockjson/api_transfers_money.json");
        Response response = RestAssured
                .given().header("Content-Type", "application/json").body(jsonBody)
                .when()
                .post("/api/transfer")
                .then().extract().response();
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("status"), "success");
        Assert.assertEquals(response.jsonPath().getString("message"), "Transfer completed");
    }

    @Test
    public void unsuccessfulMoneyTransferTest() {
        File jsonBody = new File("src/test/resources/__files/mockjson/api_transfers_INVALID.json");
        Response response = RestAssured.given().header("Content-Type", "application/json").body(jsonBody)
                .when().post("/api/transfer")
                .then().extract().response();
        Assert.assertEquals(response.getStatusCode(), 400);
        Assert.assertEquals(response.jsonPath().getString("status"), "error");
        Assert.assertEquals(response.jsonPath().getString("message"), "Insufficient funds");
    }
}
