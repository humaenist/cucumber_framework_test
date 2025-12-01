package uiTests.steps.hotel;

import io.cucumber.java.en.Then;
import uiTests.steps.TestContext;

public class HotelResultsPageSteps {

    private final TestContext context;
    public HotelResultsPageSteps(TestContext context) {
        this.context = context;
    }

    // ***************** Given steps ***************** //


    // ***************** When steps ***************** //


    // ***************** Then steps ***************** //

    @Then("The user should see found hotel offers")
    public void theUserShouldSeeFoundHotelOffers() {
        context.pm.getHotelResultsPage().verifyHotelResultsAreDisplayed();
    }

}
