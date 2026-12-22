package com.seleniumproject.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.seleniumproject.base.ApiBaseTest;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class AccountApiTest extends ApiBaseTest {

    @Test
    public void getAccountsSummaryTest() {
        Response response = RestAssured
                .given().header("Content-Type", "application/json")
                .when().get("/api/accounts/summary")
                .then().extract().response();
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("accountNumber"), "ACC-00123456");
        Assert.assertEquals(response.jsonPath().getString("balance"), "5,250.00");
    }
}
