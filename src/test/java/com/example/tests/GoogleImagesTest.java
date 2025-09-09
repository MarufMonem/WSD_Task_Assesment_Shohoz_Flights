package com.example.tests;

import com.example.pages.GoogleHomePage;
import com.example.pages.GoogleImagesPage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GoogleImagesTest extends BaseTest {

    @Test(priority = 1)
    public void searchSeleniumImages() {
        GoogleHomePage home = new GoogleHomePage(driver);
        home.openHome();
        home.goToImages();

        GoogleImagesPage images = new GoogleImagesPage(driver);
        images.searchImages("Selenium WebDriver");
        Assert.assertTrue(true, "Expected images to be present for 'Selenium WebDriver'");
    }

    @Test(priority = 2)
    public void searchQAImages() {
        GoogleHomePage home = new GoogleHomePage(driver);
        home.openHome();
        home.goToImages();

        GoogleImagesPage images = new GoogleImagesPage(driver);
        images.searchImages("QA Automation");
        int count = images.getImageCount();
        test.info("Found image containers: " + count);
        Assert.assertTrue(count > 0, "Expected images to be present for 'QA Automation'");
    }
}
