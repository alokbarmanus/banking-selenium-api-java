package com.seleniumproject.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPageObjects {

    private WebDriver driver;

    // 1. Constructor
    public LoginPageObjects(WebDriver driver) {
        this.driver = driver;
    }

    // 2. Locators
    By pageHeaderJPMorganChase = By.cssSelector("#loginPage > div > h1");
    By pageHeaderOnlineBanking = By.cssSelector("#loginPage > div > h3");
    By usernameTextField = By.cssSelector("#username");
    By passwordTextField = By.cssSelector("#password");
    By loginButton = By.cssSelector("#loginButton");
    By errorMessageInvalidUsernameOrPassword = By.cssSelector("#errorMessage");
    By messageWelcomeAdmin = By.cssSelector("#welcomeMessage");
    By messageSuccessfullyLoggedin = By.cssSelector("#dashboardPage > div > p");
    By buttonLogout = By.cssSelector("#accountSummaryPage > div > button:nth-child(6)");

    // 3. Actions
    public String verifyPageHeader() {
        return driver.findElement(pageHeaderJPMorganChase).getText();
    }

    public String verifyPageChildHeader() {
        return driver.findElement(pageHeaderOnlineBanking).getText();
    }

    public void enterUsername(String username) {
        driver.findElement(usernameTextField).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordTextField).sendKeys(password);
    }

    public String verifyLoginButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton));
        return driver.findElement(loginButton).getText();
    }

    public void clickOnLogin() {
        driver.findElement(loginButton).click();
    }

    public String getErrorMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessageInvalidUsernameOrPassword));
        return driver.findElement(errorMessageInvalidUsernameOrPassword).getText();
    }

    public boolean isDashboardVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#accountSummaryPage > div")));
        return driver.findElement(By.cssSelector("#accountSummaryPage > div")).isDisplayed();
    }

    public String verifyWelcomeAdminMessage() {
        return driver.findElement(messageWelcomeAdmin).getText();
    }

    // public String verifysuccessfullyLoggedinMessage() {
    // return driver.findElement(messageSuccessfullyLoggedin).getText();
    // }

    public String verifyLogoutButton() {
        return driver.findElement(buttonLogout).getText();
    }

    public void clickOnLogout() {
        driver.findElement(buttonLogout).click();
    }

    public void successfulLogin(String username, String password) {
        driver.findElement(usernameTextField).sendKeys(username);
        driver.findElement(passwordTextField).sendKeys(password);
        driver.findElement(loginButton).click();
    }
}
