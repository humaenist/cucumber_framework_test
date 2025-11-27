package uiTests.pages;

import uiTests.pages.hotel.HotelAccountPage;
import uiTests.pages.hotel.HotelAuthPage;
import uiTests.pages.hotel.HotelHomePage;
import uiTests.pages.hotel.MyAccountPage;
import uiTests.steps.TestContext;

public class PageManager {

    private final TestContext context;

    private HotelHomePage hotelHomePage;
    private HotelAuthPage hotelAuthPage;
    private HotelAccountPage hotelAccountPage;
    private MyAccountPage myAccountPage;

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

    public MyAccountPage getMyAccountPage() {
        return (myAccountPage == null) ? myAccountPage = new MyAccountPage(context) : myAccountPage;
    }


}
