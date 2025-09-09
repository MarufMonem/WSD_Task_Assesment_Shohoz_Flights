package com.example.utils;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.function.Supplier;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestUtils {
    private WebDriver driver;
    private WebDriverWait wait;

    public TestUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void waitForVisibility(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void waitForClickable(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void waitForNumberOfElements(Supplier<Integer> supplier, int minCount) {
        // simple polling until supplier returns >= minCount or timeout
        long end = System.currentTimeMillis() + 15000;
        while (System.currentTimeMillis() < end) {
            try {
                if (supplier.get() >= minCount) return;
            } catch (Exception e) {
                // ignore and retry
            }
            try { Thread.sleep(300); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
    }

    public String takeScreenshot(String name) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String dir = System.getProperty("user.dir") + File.separator + "reports" + File.separator + "screenshots";
            new File(dir).mkdirs();
            String path = dir + File.separator + name;
            FileUtils.copyFile(src, new File(path));
            return path;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }
}
