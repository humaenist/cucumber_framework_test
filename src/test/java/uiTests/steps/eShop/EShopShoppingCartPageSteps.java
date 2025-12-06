package uiTests.steps.eShop;

import uiTests.steps.TestContext;
import io.cucumber.java.en.When;

public class EShopShoppingCartPageSteps {

    private final TestContext context;

    public EShopShoppingCartPageSteps(TestContext context) {
        this.context = context;

    }

    @When("^The user press checkout in eshop$")
    public void theUserPressCheckoutInEshop() {
        context.pm.getEShopShoppingCartPage().pressCheckout();
    }

}

