package com.seleniumproject.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TransferMoneyPageObjects {

    private WebDriver driver;

    // 1. Constructor
    public TransferMoneyPageObjects(WebDriver driver) {
        this.driver = driver;
    }

    // 2. Locaors
    By pageHeader_TransferMoney = By.cssSelector("#transferPage > div > h3");
    By input_ToAccountNumber = By.cssSelector("#toAccount");
    By input_Amount = By.cssSelector("#transferAmount");
    By button_SubmitTransfer = By.cssSelector("#submitTransferButton");
    By message_TransferSuccessful = By.cssSelector("#transferSuccess");
    By message_InsufficientFunds = By.cssSelector("#transferError");

    // 3. Actions
    public String verifyTransferMoneyLabel() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageHeader_TransferMoney));
        return driver.findElement(pageHeader_TransferMoney).getText();
    }

    public void enterToAccountNumber(String accountNumber) {
        driver.findElement(input_ToAccountNumber).sendKeys(accountNumber);
    }

    public void enterAmount(String amount) {
        driver.findElement(input_Amount).sendKeys(amount);
    }

    public String verifySubmitTransferButton() {
        return driver.findElement(button_SubmitTransfer).getText();
    }

    public void clickOnSubmitTransferButton() {
        driver.findElement(button_SubmitTransfer).click();
    }

    public String verifyTransferSuccessfulMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(message_TransferSuccessful));
        return driver.findElement(message_TransferSuccessful).getText();
    }

    public String verifyInsufficientFundsMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(message_InsufficientFunds));
        return driver.findElement(message_InsufficientFunds).getText();
    }
}
