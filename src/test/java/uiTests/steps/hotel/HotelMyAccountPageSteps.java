package uiTests.steps.hotel;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import uiTests.steps.TestContext;

public class HotelMyAccountPageSteps {

    private final TestContext context;

    public HotelMyAccountPageSteps(TestContext context) {
        this.context = context;
    }

    // ***************** Given steps ***************** //

    @Given("The user clicked on my addresses option in the profile")
    public void theUserClickedOnMyAddressOptionInTheProfile(){
        context.pm.getHotelMyAccountPage().clickMyAddressLink();
    }


    // ***************** When steps ***************** //

    @When("The user press add a new address")
    public void theUserPressAddNewAddress(){
        context.pm.getHotelMyAccountPage().clickAddNewAddressLink();
    }


    // ***************** Then steps ***************** //

    @Then("The user should see the account created")
    public void theUserShouldSeeTheAccountCreated(){
        context.pm.getHotelMyAccountPage().validateAccountCreation();
    }

}
