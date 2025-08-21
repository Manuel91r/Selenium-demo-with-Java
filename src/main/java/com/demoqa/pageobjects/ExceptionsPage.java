package com.demoqa.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ExceptionsPage extends BasePage {
    private By buttonVisibleAfterLocator =  By.id("visibleAfter");
    private By secondParagraphLocator =  By.id("section2Content");
    private By secondHeaderLocator = By.id("section2Heading");
    private By firstParagraphLocator = By.id("section1Heading");

    public ExceptionsPage(WebDriver driver) {
        super(driver);
    }

    public void visitDynamicPropertiesPage() {
        super.visit("https://demoqa.com/dynamic-properties");
    }

    public void visitAccordianPage() {
        super.visit("https://demoqa.com/accordian");
    }

    public void clickButtonVisibleAfter() {
        driver.findElement(buttonVisibleAfterLocator).click();
    }

    public boolean isButtonVisibleAfterDisplayed() {
        return waitForIsDisplayed(buttonVisibleAfterLocator);
    }

    public boolean secondParagraphDisplayed() {
        return waitForIsDisplayed(secondParagraphLocator);
    }

    public void clickSecondHeader() {
        driver.findElement(secondHeaderLocator).click();
    }

    public boolean firstParagraphDisplayed() {
        return isDisplayed(firstParagraphLocator);
    }

    public boolean isFirstParagraphNotDisplayed() {
        return waitForIsNotDisplayed(secondParagraphLocator);
    }
}
