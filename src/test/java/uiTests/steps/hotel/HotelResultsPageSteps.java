package uiTests.steps.hotel;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import uiTests.steps.TestContext;

public class HotelResultsPageSteps {

    private final TestContext context;
    public HotelResultsPageSteps(TestContext context) {
        this.context = context;
    }

    // ***************** Given steps ***************** //


    // ***************** When steps ***************** //

    @When("The user selects book now the first hotel")
    public void theUserSelectsBookNowTheFirstHotel() {
        context.pm.getHotelResultsPage().selectBookNowTheFirstHotel();
    }

    @When("The user confirms the hotel selection in shopping cart")
    public void theUserConfirmsTheHotelSelectionInShoppingCart() {
        context.pm.getHotelResultsPage().proceedToCheckout();
    }


    // ***************** Then steps ***************** //

    @Then("The user should see found hotel offers")
    public void theUserShouldSeeFoundHotelOffers() {
        context.pm.getHotelResultsPage().verifyHotelResultsAreDisplayed();
    }

}
