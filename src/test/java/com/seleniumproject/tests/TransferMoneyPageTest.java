package com.seleniumproject.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.seleniumproject.base.BaseTest;
import com.seleniumproject.pages.AccountSummaryPageObjects;
import com.seleniumproject.pages.LoginPageObjects;
import com.seleniumproject.pages.TransferMoneyPageObjects;

public class TransferMoneyPageTest extends BaseTest {

    LoginPageObjects loginPageObjects;
    AccountSummaryPageObjects accountSummaryPageObjects;
    TransferMoneyPageObjects transferMoneyPageObjects;

    @Test
    public void verifyTTransferMoneyPageFields() {
        loginPageObjects = new LoginPageObjects(driver);
        accountSummaryPageObjects = new AccountSummaryPageObjects(driver);
        transferMoneyPageObjects = new TransferMoneyPageObjects(driver);
        loginPageObjects.successfulLogin("Admin", "admin123");
        accountSummaryPageObjects.clickOnTransferMoneyButton();
        Assert.assertEquals(transferMoneyPageObjects.verifyTransferMoneyLabel(), "Transfer Money");
        Assert.assertEquals(transferMoneyPageObjects.verifySubmitTransferButton(), "Submit Transfer");
    }

    @Test
    public void initiateUnsuccessfulTransferMoney() {
        loginPageObjects = new LoginPageObjects(driver);
        accountSummaryPageObjects = new AccountSummaryPageObjects(driver);
        transferMoneyPageObjects = new TransferMoneyPageObjects(driver);
        loginPageObjects.successfulLogin("Admin", "admin123");
        accountSummaryPageObjects.clickOnTransferMoneyButton();
        transferMoneyPageObjects.enterToAccountNumber("INVALID");
        transferMoneyPageObjects.enterAmount("100");
        transferMoneyPageObjects.clickOnSubmitTransferButton();
        Assert.assertEquals(transferMoneyPageObjects.verifyInsufficientFundsMessage(), "Insufficient funds.");
    }

    @Test
    public void initiateSuccessfulTransferMoney() {
        loginPageObjects = new LoginPageObjects(driver);
        accountSummaryPageObjects = new AccountSummaryPageObjects(driver);
        transferMoneyPageObjects = new TransferMoneyPageObjects(driver);
        loginPageObjects.successfulLogin("Admin", "admin123");
        accountSummaryPageObjects.clickOnTransferMoneyButton();
        transferMoneyPageObjects.enterToAccountNumber("1234567890");
        transferMoneyPageObjects.enterAmount("100");
        transferMoneyPageObjects.clickOnSubmitTransferButton();
        Assert.assertEquals(transferMoneyPageObjects.verifyTransferSuccessfulMessage(), "Transfer successful!");
    }
}
