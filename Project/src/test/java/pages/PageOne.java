package pages;

import uistore.PageOneUi;
import utils.WebDriverHelper;

public class PageOne {

    WebDriverHelper helper;
    String path = "testData/data.xlsx";
    public PageOne(WebDriverHelper helper){
        this.helper = helper;
    }

    public void searchShorts(){
        String adat
        helper.sendKeys(PageOneUi.searchBar, );
    }

}
