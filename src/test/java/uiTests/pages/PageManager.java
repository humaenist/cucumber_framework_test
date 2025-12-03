package uiTests.pages;

import uiTests.pages.hotel.*;
import uiTests.steps.TestContext;

public class PageManager {

    private final TestContext context;

    private HotelHomePage hotelHomePage;
    private HotelAuthPage hotelAuthPage;
    private HotelAccountPage hotelAccountPage;
    private HotelMyAccountPage hotelMyAccountPage;
    private HotelResultsPage hotelResultsPage;

    public PageManager(TestContext context) {
        this.context = context;
    }

    public HotelHomePage getHotelHomePage() {
        return (hotelHomePage == null) ? hotelHomePage = new HotelHomePage(context) : hotelHomePage;
    }

    public HotelAuthPage getHotelAuthPage() {
        return (hotelAuthPage == null) ? hotelAuthPage = new HotelAuthPage(context) : hotelAuthPage;
    }

    public HotelAccountPage getHotelAccountPage() {
        return (hotelAccountPage == null) ? hotelAccountPage = new HotelAccountPage(context) : hotelAccountPage;
    }

    public HotelMyAccountPage getHotelMyAccountPage() {
        return (hotelMyAccountPage == null) ? hotelMyAccountPage = new HotelMyAccountPage(context) : hotelMyAccountPage;
    }

    public HotelResultsPage getHotelResultsPage() {
        return (hotelResultsPage == null) ? hotelResultsPage = new HotelResultsPage(context) : hotelResultsPage;
    }

}
