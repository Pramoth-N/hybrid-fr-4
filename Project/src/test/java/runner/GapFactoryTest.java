package runner;

import java.util.Set;

import org.openqa.selenium.NoSuchSessionException;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.Status;

import pages.PageOne;
import utils.Base;
import utils.LoggerHandler;
import utils.Reporter;
import utils.Screenshot;
import utils.WebDriverHelper;

public class GapFactoryTest extends Base {
    public WebDriverHelper helper;
    public ExtentReports extent;
    public PageOne pageOne;

    @BeforeClass
    public void beforeClass() {
        extent = Reporter.generateExtentReport("Test Report");
    }

    @AfterClass
    public void flushOut() {
        extent.flush();
    }

    @BeforeMethod
    public void setUp() {
        openBrowser();
        helper = new WebDriverHelper(driver);
        pageOne = new PageOne(helper);
        pageOne.closeModal();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            Reporter.test.log(Status.FAIL, "Test Failed: " + result.getThrowable());
            Reporter.attachScreenshotToReport("fail-ss", Reporter.test, "Test failed");
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            Reporter.test.log(Status.PASS, "Test Passed");
        } else if (result.getStatus() == ITestResult.SKIP) {
            Reporter.test.log(Status.SKIP, "Test Skipped: " + result.getThrowable());
        }
        try {
            if (driver != null) {
                driver.quit();
            }
        } catch (NoSuchSessionException e) {
            // Session already closed - safe to ignore
        }
    }

    @Test
    public void testOne() {
        Reporter.test = extent.createTest("Test Execution One");
        driver.navigate().refresh();
        Reporter.test.info("refresh window");
        LoggerHandler.info("refresh window");
        helper.waitTillPageReady();
        pageOne.searchShorts();
        helper.waitTillPageReady();
        Screenshot.captureScreenShot("shorts_screenshot");
        Assert.assertTrue(pageOne.isHeaderMatch());
    }

    @Test
    public void testTwo() {
        Reporter.test = extent.createTest("Test Execution Two");
        pageOne.clickJeansCategory();
        helper.waitTillPageReady();
        pageOne.closeModal();
        pageOne.drawOffer();
        Assert.assertTrue(driver.getCurrentUrl().contains("jeans"));
        Screenshot.captureScreenShot("screenshot");
    }
    
    @Test
    public void testThree(){
        Reporter.test = extent.createTest("Test Execution Three");
        Set<String> parentHandles = driver.getWindowHandles();
        pageOne.clickPrivacyPolicy();
        helper.waitForNewWindow(5, parentHandles.size());
        helper.switchToNewWindow(parentHandles);
        pageOne.clickGapInc();
        Assert.assertTrue(driver.getCurrentUrl().contains("gap-inc"));
        LoggerHandler.debug(driver.getCurrentUrl());
        System.out.println(driver.getCurrentUrl());
        Screenshot.captureScreenShot("gap-inc_screenshot");
        Reporter.attachScreenshotToReport("screenshot", Reporter.test, "Screenshot");
        // try {
        //     Thread.sleep(300000);
        // } catch (InterruptedException e) {
        //     e.printStackTrace();
        // }
    }
}