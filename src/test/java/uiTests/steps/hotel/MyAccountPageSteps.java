package uiTests.steps.hotel;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import uiTests.steps.TestContext;

public class MyAccountPageSteps {

    private final TestContext context;

    public MyAccountPageSteps(TestContext context) {
        this.context = context;
    }

    // ***************** Given steps ***************** //


    // ***************** When steps ***************** //


    // ***************** Then steps ***************** //

    @Then("The user should see the account created")
    public void theUserShouldSeeTheAccountCreated(){
        context.pm.getMyAccountPage().validateAccountCreation();
    }

}
