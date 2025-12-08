package uiTests.pages;

import uiTests.pages.eShop.*;
import uiTests.pages.hotel.*;
import uiTests.steps.TestContext;

public class PageManager {

    private final TestContext context;

    private HotelHomePage hotelHomePage;
    private HotelAuthPage hotelAuthPage;
    private HotelAccountPage hotelAccountPage;
    private HotelMyAccountPage hotelMyAccountPage;
    private HotelResultsPage hotelResultsPage;
    private HotelOrderPage hotelOrderPage;
    private HotelOrderSummaryPage hotelOrderSummaryPage;
    private HotelOrderConfirmationPage hotelOrderConfirmationPage;
    private HotelAddressPage hotelAddressPage;

    private EshopHomePage eShopHomePage;
    private EshopLoginPage eShopLoginPage;
    private EshopNewAccountPage eShopNewAccountPage;
    private EShopMyAccountPage eShopMyAccountPage;
    private EShopOrderHistoryPage eShopOrderHistoryPage;
    private EShopOrderPage eShopOrderPage;
    private EShopProductPage eShopProductPage;
    private EShopShoppingCartPage eShopShoppingCartPage;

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

    public HotelOrderPage getHotelOrderPage() {
        return (hotelOrderPage == null) ? hotelOrderPage = new HotelOrderPage(context) : hotelOrderPage;
    }

    public HotelOrderSummaryPage getHotelOrderSummaryPage() {
        return (hotelOrderSummaryPage == null) ? hotelOrderSummaryPage = new HotelOrderSummaryPage(context) : hotelOrderSummaryPage;
    }

    public HotelOrderConfirmationPage getHotelOrderConfirmationPage() {
        return (hotelOrderConfirmationPage == null) ? hotelOrderConfirmationPage = new HotelOrderConfirmationPage(context) : hotelOrderConfirmationPage;
    }

    public HotelAddressPage getHotelAddressPage() {
        return (hotelAddressPage == null) ? hotelAddressPage = new HotelAddressPage(context) : hotelAddressPage;
    }


    //****** Eshop

    public EshopHomePage getEshopHomePage() {
        return (eShopHomePage == null) ? eShopHomePage = new EshopHomePage(context) : eShopHomePage;
    }

    public EshopLoginPage getEshopLoginPage() {
        return (eShopLoginPage == null) ? eShopLoginPage = new EshopLoginPage(context) : eShopLoginPage;
    }

    public EshopNewAccountPage getEshopNewAccountPage() {
        return (eShopNewAccountPage == null) ? eShopNewAccountPage = new EshopNewAccountPage(context) : eShopNewAccountPage;
    }

    public EShopMyAccountPage getEShopMyAccountPage() {
        return (eShopMyAccountPage == null) ? eShopMyAccountPage = new EShopMyAccountPage(context) : eShopMyAccountPage;
    }

    public EShopOrderHistoryPage getEShopOrderHistoryPage() {
        return (eShopOrderHistoryPage == null) ? eShopOrderHistoryPage = new EShopOrderHistoryPage(context) : eShopOrderHistoryPage;
    }

    public EShopOrderPage getEShopOrderPage() {
        return (eShopOrderPage == null) ? eShopOrderPage = new EShopOrderPage(context) : eShopOrderPage;
    }

    public EShopProductPage getEShopProductPage() {
        return (eShopProductPage == null) ? eShopProductPage = new EShopProductPage(context) : eShopProductPage;
    }

    public EShopShoppingCartPage getEShopShoppingCartPage() {
        return (eShopShoppingCartPage == null) ? eShopShoppingCartPage = new EShopShoppingCartPage(context) : eShopShoppingCartPage;
    }
}
