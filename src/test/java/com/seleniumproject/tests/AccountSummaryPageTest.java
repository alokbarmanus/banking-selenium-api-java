package com.seleniumproject.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.seleniumproject.base.BaseTest;
import com.seleniumproject.pages.AccountSummaryPageObjects;
import com.seleniumproject.pages.LoginPageObjects;
import com.seleniumproject.pages.TransferMoneyPageObjects;

public class AccountSummaryPageTest extends BaseTest {

    LoginPageObjects loginPageObjects;
    AccountSummaryPageObjects accountSummaryPageObjects;
    TransferMoneyPageObjects transferMoneyPageObjects;

    @Test
    public void verifyAccountInformation() {
        loginPageObjects = new LoginPageObjects(driver);
        accountSummaryPageObjects = new AccountSummaryPageObjects(driver);
        loginPageObjects.successfulLogin("Admin", "admin123");
        Assert.assertEquals(accountSummaryPageObjects.verifyAccountNumberLabel(), "Account Number");
        Assert.assertEquals(accountSummaryPageObjects.verifyAccountNumberValue(), "ACC-00123456");
        Assert.assertEquals(accountSummaryPageObjects.verifyAvailableBalanceLabel(), "Available Balance");
        Assert.assertEquals(accountSummaryPageObjects.verifyAvailableBalanceValue(), "$5,250.00");
        Assert.assertEquals(accountSummaryPageObjects.verifyTransferMoneyButtonLebel(), "Transfer Money");
    }

    @Test
    public void clickOnTransferMoneyButton() {
        loginPageObjects = new LoginPageObjects(driver);
        accountSummaryPageObjects = new AccountSummaryPageObjects(driver);
        transferMoneyPageObjects = new TransferMoneyPageObjects(driver);
        loginPageObjects.successfulLogin("Admin", "admin123");
        accountSummaryPageObjects.clickOnTransferMoneyButton();
        Assert.assertEquals(transferMoneyPageObjects.verifyTransferMoneyLabel(), "Transfer Money");
    }
}
