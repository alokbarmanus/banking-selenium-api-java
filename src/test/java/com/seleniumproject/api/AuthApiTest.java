package com.seleniumproject.api;

import java.io.File;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.seleniumproject.base.ApiBaseTest;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class AuthApiTest extends ApiBaseTest {

    @Test
    public void loginSuccessTest() {
        String body = "{\"username\": \"Admin\", \"password\": \"admin123\"}";

        Response response = RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post("/api/auth/login")
                .then()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("status"), "success");
    }

    @Test
    public void loginUsingInvalidCredentialsTest() {
        File jsonFile = new File("src/test/resources/__files/mockjson/api_invalid_credentials.json");
        Response response = RestAssured
                .given().header("Content-Type", "application/json").body(jsonFile)
                .when().post("/api/auth/login")
                .then().extract().response();
        Assert.assertEquals(response.getStatusCode(), 401);
        Assert.assertEquals(response.jsonPath().getString("status"), "error");
        Assert.assertEquals(response.jsonPath().getString("message"), "Invalid credentials");
    }
}
