package uiTests.steps.eShop;

import uiTests.steps.TestContext;
import io.cucumber.java.en.When;

public class EShopOrderPageSteps {

    private final TestContext context;

    public EShopOrderPageSteps(TestContext context) {
        this.context = context;

    }

    @When("^The user confirms the address in eshop$")
    public void theUserConfirmsTheAddressInEshop() {
        context.pm.getEShopOrderPage().pressContinueAddress();
    }

    @When("^The user selects the delivery method - PrestaShop `pick up in store` in eshop$")
    public void theUserSelectsTheDeliveryMethodPickupInStoreInEshop() {
        context.pm.getEShopOrderPage().pressContinueDelivery();
    }

    @When("^The user selects the Pay by Check payment option in eshop$")
    public void theUserSelectsThePayByCHeckPaymentOptionInEshop() {
        context.pm.getEShopOrderPage().payByCheckOption();
    }

    @When("^The user takes a screenshot of the order confirmation and the amount in the order in eshop$")
    public void theUserTakesScreenshotOfTheOrderInEshop() {
        context.pm.getEShopOrderPage().takeScreenshotOfTheOrder();
    }

    @When("^The user goes to the order history in eshop$")
    public void theUserGoesToOrderHistoryInEshop() {
        context.pm.getEshopHomePage().pressUserNameInLogin();
        context.pm.getEShopMyAccountPage().pressOrderHistory();
    }
}

