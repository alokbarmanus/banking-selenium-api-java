package com.seleniumproject.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.seleniumproject.base.BaseTest;
import com.seleniumproject.pages.LoginPageObjects;

public class LoginPageTest extends BaseTest {

    LoginPageObjects loginPageObjects;

    @Test
    public void verifyPageHeaderJPMorganChase() {
        loginPageObjects = new LoginPageObjects(driver);
        String mainPageHeader = loginPageObjects.verifyPageHeader();
        Assert.assertEquals(mainPageHeader, "JPMorgan Chase");
    }

    @Test
    public void verifyPageHeaderOnlineBanking() {
        loginPageObjects = new LoginPageObjects(driver);
        String childPageHeader = loginPageObjects.verifyPageChildHeader();
        Assert.assertEquals(childPageHeader, "Online Banking");
    }

    @Test
    public void loginSuccessTest() {
        loginPageObjects = new LoginPageObjects(driver);
        loginPageObjects.enterUsername("Admin");
        loginPageObjects.enterPassword("admin123");
        loginPageObjects.clickOnLogin();
        Assert.assertTrue(loginPageObjects.isDashboardVisible());
        Assert.assertEquals(loginPageObjects.verifyWelcomeAdminMessage(), "Welcome, Admin!");
        Assert.assertEquals(loginPageObjects.verifyLogoutButton(), "Logout");
    }

    @Test
    public void loginErrorTest() {
        loginPageObjects = new LoginPageObjects(driver);
        loginPageObjects.enterUsername("Admin");
        loginPageObjects.enterPassword("admin");
        loginPageObjects.clickOnLogin();
        Assert.assertEquals(loginPageObjects.getErrorMessage(), "Invalid username or password.");
    }

    @Test
    public void logoutSuccessTest() {
        loginPageObjects = new LoginPageObjects(driver);
        loginPageObjects = new LoginPageObjects(driver);
        loginPageObjects.enterUsername("Admin");
        loginPageObjects.enterPassword("admin123");
        loginPageObjects.clickOnLogin();
        Assert.assertTrue(loginPageObjects.isDashboardVisible());
        loginPageObjects.clickOnLogout();
        Assert.assertEquals(loginPageObjects.verifyLoginButton(), "Login");
    }

    // @Test
    public void serverDownMessageERR_CONNECTION_REFUSEDTest() {
        loginPageObjects = new LoginPageObjects(driver);
    }
}
