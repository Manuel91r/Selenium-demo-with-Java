package com.demoqa.tests.exceptions;

import com.demoqa.pageobjects.ExceptionsPage;
import com.demoqa.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ExceptionsTests extends BaseTest {

    @Test
    public void noSuchElementExceptionTest() {
        ExceptionsPage exceptionsPage = new ExceptionsPage(driver);
        exceptionsPage.visitDynamicPropertiesPage();
        Assert.assertTrue(exceptionsPage.isButtonVisibleAfterDisplayed(), "Button is not displayed");
        exceptionsPage.clickButtonVisibleAfter();
    }

    @Test
    public void staleElementReferenceExceptionTest() {
        ExceptionsPage exceptionsPage = new ExceptionsPage(driver);
        exceptionsPage.visitAccordianPage();
        Assert.assertTrue(exceptionsPage.firstParagraphDisplayed(), "First paragraph is not displayed");
        Assert.assertFalse(exceptionsPage.secondParagraphDisplayed(), "Second paragraph is displayed");
        exceptionsPage.clickSecondHeader();
        Assert.assertTrue(exceptionsPage.secondParagraphDisplayed(), "Second paragraph is not displayed");
        Assert.assertTrue(exceptionsPage.isFirstParagraphNotDisplayed(), "First Paragraph is displayed");
    }
}
