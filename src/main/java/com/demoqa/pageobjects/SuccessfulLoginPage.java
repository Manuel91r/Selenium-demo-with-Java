package com.demoqa.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SuccessfulLoginPage extends BasePage {
    private By searchBoxLocator = By.id("searchBox");
    private By deleteAccountLocator = By.xpath("//button[text()='Delete Account']");
    private By logOutButtonLocator = By.xpath("//button[text()='Log out']");

    public SuccessfulLoginPage(WebDriver driver) {
        super(driver);
    }

    public boolean isSearchBoxDisplayed() {
        return isDisplayed(searchBoxLocator);
    }

    public void clickSearchBox() {
        waitForElement(searchBoxLocator);
    }

    public boolean isDeleteAccountDisplayed() {
        return isDisplayed(deleteAccountLocator);
    }

    public void clickDeleteAccount() {
        waitForElement(deleteAccountLocator);
    }

    public boolean isLogOutButtonDisplayed() {
        return isDisplayed(logOutButtonLocator);
    }

    public void load() {
        waitForElement(logOutButtonLocator);
    }
}