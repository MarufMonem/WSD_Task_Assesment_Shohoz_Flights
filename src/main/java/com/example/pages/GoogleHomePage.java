package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/*
 * GoogleHomePage: opens google and navigates to Images section
 * Note: Google may show a cookies dialog in some regions which this simple example does not handle.
 */
public class GoogleHomePage extends BasePage {

    @FindBy(name = "q")
    private WebElement searchBox;

    @FindBy(linkText = "Images")
    private WebElement imagesLink;

    public GoogleHomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void openHome() {
        driver.get("https://www.google.com/");
    }

    public void goToImages() {
        // click Images link (visible on top-right sometimes), fallback to using /imghp
        try {
            imagesLink.click();
        } catch (Exception e) {
            driver.get("https://www.google.com/imghp");
        }
    }

    public void search(String keyword) {
        type(searchBox, keyword);
        searchBox.submit();
    }
}
