package runner;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;

import pages.PageOne;
import utils.Base;
import utils.LoggerHandler;
import utils.Reporter;
import utils.WebDriverHelper;

public class GapFactoryTest extends Base{
    public WebDriverHelper helper;
    public ExtentReports extent;
    public PageOne pageOne;
    @BeforeClass
    public void beforeClass(){
        extent = Reporter.generateExtentReport("Test Report");
    }

    @AfterClass
    public void flushOut(){
        extent.flush();
    }


    @BeforeMethod
    public void setUp(){
        openBrowser();
        helper = new WebDriverHelper(driver);
        pageOne = new PageOne(helper);
    }


    @AfterMethod
    public void tearDown(){
        driver.quit();
    }


    @Test
    public void testOne(){
        Reporter.test = extent.createTest("Test Execution")''
        driver.navigate().refresh();
        Reporter.test.info("refresh window");
        LoggerHandler.info("refresh window");
    }
}
