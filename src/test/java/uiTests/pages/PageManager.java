package uiTests.pages;

import uiTests.pages.eShop.EshopHomePage;
import uiTests.pages.hotel.*;
import uiTests.steps.TestContext;

public class PageManager {

    private final TestContext context;

    private HotelHomePage hotelHomePage;
    private HotelAuthPage hotelAuthPage;
    private HotelAccountPage hotelAccountPage;
    private MyAccountPage myAccountPage;
    private HotelResultsPage hotelResultsPage;

    private EshopHomePage eShopHomePage;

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

    public HotelResultsPage getHotelResultsPage() {
        return (hotelResultsPage == null) ? hotelResultsPage = new HotelResultsPage(context) : hotelResultsPage;
    }


    //****** Eshop

    public EshopHomePage getEshopHomePage() {
        return (eShopHomePage == null) ? eShopHomePage = new EshopHomePage(context) : eShopHomePage;
    }
}
