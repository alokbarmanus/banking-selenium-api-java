package com.seleniumproject.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountSummaryPageObjects {

    private WebDriver driver;

    // 1. Constructor
    public AccountSummaryPageObjects(WebDriver driver) {
        this.driver = driver;
    }

    // 2. Locators
    By label_AccountNumber = By.cssSelector("#accountSummaryPage > div > div > p:nth-child(1)");
    By value_AccountNumber = By.cssSelector("#accountNumber");
    By label_AvailableBalance = By.cssSelector("#accountSummaryPage > div > div > p:nth-child(3)");
    By value_AvailableBalance = By.cssSelector("#accountBalance");
    By button_TransferMoney = By.cssSelector("#transferButton");

    // Action functions
    public String verifyAccountNumberLabel() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(label_AccountNumber));
        return driver.findElement(label_AccountNumber).getText();
    }

    public String verifyAccountNumberValue() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(value_AccountNumber));
        return driver.findElement(value_AccountNumber).getText();
    }

    public String verifyAvailableBalanceLabel() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(label_AvailableBalance));
        return driver.findElement(label_AvailableBalance).getText();
    }

    public String verifyAvailableBalanceValue() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(value_AvailableBalance));
        return driver.findElement(value_AvailableBalance).getText();
    }

    public String verifyTransferMoneyButtonLebel() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(button_TransferMoney));
        return driver.findElement(button_TransferMoney).getText();
    }

    public void clickOnTransferMoneyButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(button_TransferMoney));
        driver.findElement(button_TransferMoney).click();
    }
}
