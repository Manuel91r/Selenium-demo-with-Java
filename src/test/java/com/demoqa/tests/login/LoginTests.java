package com.demoqa.tests.login;

import com.demoqa.pageobjects.LoginPage;
import com.demoqa.pageobjects.SuccessfulLoginPage;
import com.demoqa.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {
    @Test(groups = {"positive", "regression", "smoke"})
    public void testLoginFunctionality() {
        logger.info("Starting test login functionality");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.visit();
        SuccessfulLoginPage successfulLoginPage = loginPage.executeLogin("manuelr", "Manuelr91/!");
        successfulLoginPage.load();
        logger.info("Verify the login functionality");
        Assert.assertEquals(successfulLoginPage.getCurrentUrl(), "https://demoqa.com/profile");
        Assert.assertTrue(successfulLoginPage.isSearchBoxDisplayed());
        Assert.assertTrue(successfulLoginPage.isDeleteAccountDisplayed());
        Assert.assertTrue(successfulLoginPage.isLogOutButtonDisplayed());
    }

    @Parameters({"username", "password", "expectedErrorMessage"})
    @Test(groups = {"negative", "regression"})
    public void negativeLoginTest(String username, String password, String expectedErrorMessage) {
        logger.info("Starting negative login test");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.visit();
        loginPage.executeLogin(username, password);
        Assert.assertEquals(loginPage.getErrorMessage(), expectedErrorMessage);
    }
}