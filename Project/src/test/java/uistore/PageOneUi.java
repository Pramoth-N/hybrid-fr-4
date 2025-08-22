package uistore;

import org.openqa.selenium.By;

public class PageOneUi {
    public static By searchBar = By.name("searchText");
    public static By resultHeader = By.cssSelector("#search h1");
    public static By girls = By.cssSelector("ul.topnav > li:nth-child(4)");
    public static By jeans = By.cssSelector("a[aria-label='categories jeans']");
    public static By privacyPolicy = By.cssSelector("#onetrust-policy-text > a");
    public static By close = By.cssSelector("#fui-modal- ~ button");
    public static By popUpDrawer = By.cssSelector("button.promoDrawer__wrapper");
    public static By tapToApplyBtn = By.className("pd__tap-to-apply");
    public static By careers = By.cssSelector("#uxNavTranslatedOnly > li:nth-child(3)");
    public static By gapInc = By.cssSelector("#uxNavTranslatedOnly > li:nth-child(3) > ul > li:nth-child(6) > a");
}
