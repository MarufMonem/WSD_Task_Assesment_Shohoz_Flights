package com.example.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import com.example.utils.TestUtils;

public class BasePage {
    protected WebDriver driver;
    protected TestUtils utils;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.utils = new TestUtils(driver);
    }

    protected void click(WebElement element) {
        utils.waitForVisibility(element);
        element.click();
    }

    protected void type(WebElement element, String text) {
        utils.waitForVisibility(element);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(WebElement element) {
        utils.waitForVisibility(element);
        return element.getText();
    }

    protected void scrollToElement(WebElement element) {
        utils.scrollToElement(element);
    }

    protected void executeJs(String script) {
        ((JavascriptExecutor) driver).executeScript(script);
    }
}
