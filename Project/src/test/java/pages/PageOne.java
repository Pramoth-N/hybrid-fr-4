package pages;

import java.io.IOException;
import java.util.Set;

import uistore.PageOneUi;
import utils.ExcelReader;
import utils.LoggerHandler;
import utils.Reporter;
import utils.WebDriverHelper;

public class PageOne {

    WebDriverHelper helper;
    String path = "testData/data.xlsx";
    public PageOne(WebDriverHelper helper){
        this.helper = helper;
    }

    public void closeModal(){
        try {
            helper.waitForElementToBeVisible(PageOneUi.close, 2);
            helper.clickOnElement(PageOneUi.close);
        } catch (Exception e) {
            System.err.println(e.getMessage());
            LoggerHandler.logger.error("Button not found" , e);
        }
    }
    public void searchShorts(){
        
        String data;
        try {
            data = ExcelReader.readdata(path, "Sheet1", 0, 0);
            helper.sendKeys(PageOneUi.searchBar, data);
            helper.enterAction(PageOneUi.searchBar);
        } catch (IOException e) {
            e.printStackTrace();
            Reporter.test.fail("No data found on Sheet");
            LoggerHandler.logger.error("No data found on Sheet", e);
        }
    }

    public boolean isHeaderMatch(){
        try {
            return helper.getText(PageOneUi.resultHeader).contains( ExcelReader.readdata(path, "Sheet1", 0, 0));
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void clickJeansCategory(){
        helper.hoverOverElement(PageOneUi.girls);
        helper.waitForElementToBeVisible(PageOneUi.jeans, 5);
        helper.clickOnElement(PageOneUi.jeans );
    }

    public void drawOffer(){
        helper.clickOnElement(PageOneUi.popUpDrawer);
        helper.waitForElementToBeVisible(PageOneUi.tapToApplyBtn, 5);
        helper.clickOnElement(PageOneUi.tapToApplyBtn);
        try{Thread.sleep(500);} catch(InterruptedException e){e.printStackTrace();}
        helper.clickOnElement(PageOneUi.tapToApplyBtn);
        LoggerHandler.info("click on tap to apply");
        Reporter.test.info("click on tap to apply");
    }
    
    public void clickPrivacyPolicy(){
        helper.waitForElementToBeVisible(PageOneUi.privacyPolicy, 5);
        helper.clickOnElement(PageOneUi.privacyPolicy);
        LoggerHandler.info("click on New");
    }
    public void clickGapInc(){
        helper.waitTillPageReady();
        helper.hoverOverElement(PageOneUi.careers);
        try{Thread.sleep(1000);} catch(InterruptedException e){e.printStackTrace();}
        helper.waitForElementToBeVisible(PageOneUi.gapInc, 5);
        helper.clickOnElement(PageOneUi.gapInc);
        helper.waitTillPageReady();
    }
}
