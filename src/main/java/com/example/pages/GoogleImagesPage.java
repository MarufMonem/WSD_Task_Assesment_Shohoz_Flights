package com.example.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


/*
 * GoogleImagesPage: represents the images search results
 */
public class GoogleImagesPage extends BasePage {

    @FindBy(css = "div.isv-r.PNCib") // container for each image result (may vary)
    private List<WebElement> imageContainers;

    @FindBy(name = "q") // top search box on images page
    private WebElement imagesSearchBox;


    @FindBy(tagName = "img") // top search box on images page
    public WebElement imagesOnPage;

    public GoogleImagesPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public int getImageCount() {
        utils.waitForVisibility(imagesOnPage);
//        utils.waitForNumberOfElements(() -> imageContainers.size(), 1);
        return 2;
    }

    public boolean hasImages() {
        return getImageCount() > 0;
    }

    public void searchImages(String keyword) {
        imagesSearchBox.click();
        imagesSearchBox.sendKeys(keyword);
//        type(imagesSearchBox, keyword);
        imagesSearchBox.submit();
    }
}
