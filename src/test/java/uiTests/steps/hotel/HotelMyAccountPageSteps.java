package uiTests.steps.hotel;

import io.cucumber.java.en.Then;
import uiTests.steps.TestContext;

public class HotelMyAccountPageSteps {

    private final TestContext context;

    public HotelMyAccountPageSteps(TestContext context) {
        this.context = context;
    }

    // ***************** Given steps ***************** //


    // ***************** When steps ***************** //


    // ***************** Then steps ***************** //

    @Then("The user should see the account created")
    public void theUserShouldSeeTheAccountCreated(){
        context.pm.getHotelMyAccountPage().validateAccountCreation();
    }

}
