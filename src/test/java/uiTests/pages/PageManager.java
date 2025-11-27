package uiTests.pages;

import uiTests.pages.hotel.HotelHomePage;
import uiTests.steps.TestContext;

public class PageManager {

    private final TestContext context;

  //  private BasePage basePage;

    private HotelHomePage hotelHomePage;


    public PageManager(TestContext context) {
        this.context = context;
    }
/*
    public BasePage getBasePage() {
        return (basePage == null) ? basePage = new BasePage(context) : basePage;
    }

*/
    public HotelHomePage getHotelHomePage() {
        return (hotelHomePage == null) ? hotelHomePage = new HotelHomePage(context) : hotelHomePage;
    }



}
