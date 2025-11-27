package uiTests.steps.hotel;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import uiTests.steps.TestContext;

public class HotelHomePageSteps {

    private final TestContext context;

    public HotelHomePageSteps(TestContext context) {
        this.context = context;
    }


    // ***************** Given steps ***************** //

    @Given("The user loaded the hotel main page")
    public void theUserLoadedTheHotelMainPage() {
        context.pm.getHotelHomePage().loadHomePage();
    }

    // ***************** When steps ***************** //

    @When("The user clicks Sign in button")
    public void theUserClicksSignInButton() {
        context.pm.getHotelHomePage().clickSignInLink();
    }

    // ***************** Then steps ***************** //


}
