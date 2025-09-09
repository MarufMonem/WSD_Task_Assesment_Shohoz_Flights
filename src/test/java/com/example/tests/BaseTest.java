package com.example.tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.example.pages.ShohozAirTicketHomePage;
import com.example.utils.ExtentManager;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;
import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected static ExtentReports extent;
    protected ExtentTest test;
    WebDriverWait wait;
    ShohozAirTicketHomePage ticketPage;

    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        extent = ExtentManager.getInstance();
        driver = WebDriverManager.chromedriver().create();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

    }

//    @AfterSuite(alwaysRun = true)
//    public void afterSuite() {
//        extent.flush();
//    }

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method) {
         test = extent.createTest(method.getName());
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    @AfterSuite(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            // attach screenshot if failed
            try {
                String path = new com.example.utils.TestUtils(driver).takeScreenshot(result.getName() + "_fail.png");
                if (path != null) {
                    test.fail("Screenshot: " + path);
                }
                test.fail(result.getThrowable());
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            try {
                String path = new com.example.utils.TestUtils(driver).takeScreenshot(result.getName() + "_pass.png");
                if (path != null) {
                    test.pass("Screenshot: " + path);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (driver != null) {
            driver.quit();
        }
        extent.flush();
    }
}
