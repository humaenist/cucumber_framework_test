package uiTests.steps.hotel;

import io.cucumber.java.en.When;
import uiTests.steps.TestContext;

public class HotelOrderSummaryPageSteps {

    private final TestContext context;
    public HotelOrderSummaryPageSteps(TestContext context) {
        this.context = context;
    }

    // ***************** Given steps ***************** //


    // ***************** When steps ***************** //

    @When("The user confirms the order")
    public void theUserConfirmsTheOrder() {
        context.pm.getHotelOrderSummaryPage().confirmOrder();
    }


    // ***************** Then steps ***************** //


}
