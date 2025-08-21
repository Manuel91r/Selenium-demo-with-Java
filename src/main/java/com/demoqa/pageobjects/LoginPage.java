package com.demoqa.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {
    private By usernameInputLocator = By.id("userName");
    private By passwordInputLocator = By.id("password");
    private By loginButtonLocator = By.id("login");
    //private By errorMessageLocator = By.xpath("//p[@id='loginError']");
    private By errorMessageLocator = By.id("name");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void visit () {
        super.visit("https://demoqa.com/login");
    }

    public void enterUsername(String username) {
        driver.findElement(usernameInputLocator).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordInputLocator).sendKeys(password);
    }

    public void clickLoginButton() {
        driver.findElement(loginButtonLocator).click();
    }

    public SuccessfulLoginPage executeLogin(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        return new SuccessfulLoginPage(driver);
    }

    public String getErrorMessage() {
        WebElement errorMessageElement = waitForElement(errorMessageLocator);
        return errorMessageElement.getText();
    }
}
