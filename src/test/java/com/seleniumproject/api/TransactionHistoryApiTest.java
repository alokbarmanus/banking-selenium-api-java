package com.seleniumproject.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.seleniumproject.base.ApiBaseTest;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class TransactionHistoryApiTest extends ApiBaseTest {

    @Test
    public void viewTransactionHistoryTest() {
        Response response = RestAssured.given().header("Content-Type", "application/json")
                .when().get("/api/transactions")
                .then().extract().response();
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("transactions[0].id"), "TXN001");
        Assert.assertEquals(response.jsonPath().getString("transactions[1].id"), "TXN002");
    }

    @Test
    public void unauthorizedTransactionHistoryTest() {
        Response response = RestAssured
                .given()
                .header("Content-Type", "application/json")
                .header("Authorization", "invalid")
                .when().get("/api/transactions")
                .then().extract().response();
        Assert.assertEquals(response.getStatusCode(), 401);
        Assert.assertEquals(response.jsonPath().getString("status"), "error");
        Assert.assertEquals(response.jsonPath().getString("message"), "Unauthorized");
    }
}
