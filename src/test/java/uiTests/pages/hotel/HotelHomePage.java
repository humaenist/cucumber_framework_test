package uiTests.pages.hotel;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import uiTests.pages.BasePage;
import uiTests.steps.TestContext;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class HotelHomePage extends BasePage {


    private final By singInLinkLocator = By.cssSelector("a.user_login");
    // private final By singInLinkLocator = By.xpath("//span[text()='Sign in']");
    private final By hotelLocationLocator = By.id("hotel_location");
    private final By hotelNameLocator = By.cssSelector("i.icon-angle-down");
    private final By hotelNameSelectionLocator = By.cssSelector("li.hotel_name");
    private final By hotelSearchNowLocator = By.id("search_room_submit");

    private final By hotelNameSelectionLocator(String hotelName) {
        return By.xpath("//li[contains(@class,'hotel_name') and text()='" + hotelName + "']");
    }

    private final By hotelCheckInDateLocator = By.id("check_in_time");
    private final By hotelCheckOutDateLocator = By.id("check_out_time");

    private final By accountLinkLocator = By.id("user_info_acc");
    private final By logoutOptionLocator = By.xpath("//a[text()='Logout']");


    public HotelHomePage(TestContext context) {
        super(context);
    }


    // ******************  Methods section

    public void loadHomePage() {
        driver.manage().window().maximize();
        String url = context.configProperties.getProperty("hotelUrl");
        driver.get(url);
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("hotel_location")));
        } catch (Exception e) {
            throw new Error("Hotel home page did not load properly");
        }
    }

    public void enterHotelLocationAndHotelName(String hotelLocation, String hotelName) {
        sendKeysToWebElement(hotelLocationLocator, hotelLocation);
        clickWebElement(hotelNameLocator);
        //clickWebElement(hotelNameSelectionLocator);
        clickWebElement(hotelNameSelectionLocator(hotelName));


    }


    public void clickSignInLink() {
        this.clickWebElement(singInLinkLocator);
    }


    public void enterCheckInAndCheckOutDate() {
        DateFormat df = new SimpleDateFormat("dd-MM-yyyy");
        Date dt = new Date();
        String dataIn = df.format(dt.getTime() + (2 * 1000 * 60 * 60 * 24));
        String dataOut = df.format(new Date(dt.getTime() + (7 * 1000 * 60 * 60 * 24)));
        sendKeysToWebElement(hotelCheckInDateLocator, dataIn);
        sendKeysToWebElement(hotelCheckOutDateLocator, dataOut);

    }

    public void clickSearchNow() {
        clickWebElement(hotelSearchNowLocator);
    }

    public void logOutUser() {
        this.clickWebElement(accountLinkLocator);
        this.clickWebElement(logoutOptionLocator);
    }

}
