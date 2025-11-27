package uiTests.pages;

import uiTests.pages.hotel.HotelHomePage;
import uiTests.steps.TestContext;

public class PageManager {

    private final TestContext context;

    private HotelHomePage hotelHomePage;


    public PageManager(TestContext context) {
        this.context = context;
    }

    public HotelHomePage getHotelHomePage() {
        return (hotelHomePage == null) ? hotelHomePage = new HotelHomePage(context) : hotelHomePage;
    }



}
