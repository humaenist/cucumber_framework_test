package uiTests.pages.hotel;

import org.openqa.selenium.By;
import uiTests.pages.BasePage;
import uiTests.steps.TestContext;

public class HotelHomePage extends BasePage {


    private final By singInLinkLocator = By.cssSelector("a.user_login");
    // private final By singInLinkLocator = By.xpath("//span[text()='Sign in']");
    private final By hotelLocationLocator = By.id("hotel_location");
    private final By hotelNameLocator = By.cssSelector("i.icon-angle-down");
    private final By hotelNameSelectionLocator = By.cssSelector("li.hotel_name");
    private final By hotelNameSelectionLocator(String hotelName){
        return By.xpath("//li[contains(@class,'hotel_name') and text()='" + hotelName + "']");
    }


    public HotelHomePage(TestContext context) {
        super(context);
    }


    // ******************  Methods section

    public void loadHomePage() {
        driver.manage().window().maximize();
        driver.get(context.configProperties.getProperty("hotelUrl"));
    }

    public void enterHotelLocationAndHotelName (String hotelLocation, String hotelName){
        sendKeysToWebElement(hotelLocationLocator, hotelLocation);
        clickWebElement(hotelNameLocator);
        //clickWebElement(hotelNameSelectionLocator);
        clickWebElement(hotelNameSelectionLocator(hotelName));


    }


    public void clickSignInLink() {
        this.clickWebElement(singInLinkLocator);
    }
}
