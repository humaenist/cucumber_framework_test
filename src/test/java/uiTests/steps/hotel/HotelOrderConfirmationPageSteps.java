package uiTests.steps.hotel;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import uiTests.steps.TestContext;

public class HotelOrderConfirmationPageSteps {

    private final TestContext context;
    public HotelOrderConfirmationPageSteps(TestContext context) {
        this.context = context;
    }

    // ***************** Given steps ***************** //


    // ***************** When steps ***************** //


    // ***************** Then steps ***************** //

    @Then("The user should see the order confirmation title and alert displayed")
    public void theUserShouldSeeTheOrderConfirmationTitleAndAlertDisplayed() {
        context.pm.getHotelOrderConfirmationPage().verifyOrderConfirmationAlertDisplayed();
    }


}
