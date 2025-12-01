package uiTests.steps.hotel;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import uiTests.steps.TestContext;

public class HotelAuthPageSteps {

    private final TestContext context;

    public HotelAuthPageSteps(TestContext context) {
        this.context = context;
    }

    // ***************** Given steps ***************** //

    @Given("The user entered his email and password")
    public void theUserEnteredHisEmailAndPassword() { context.pm.getHotelAuthPage().signIn(); }


    // ***************** When steps ***************** //

    @When("The user fills in email and selects Create an account")
    public void theUserFillsInEmailAndSelectsCreateAnAccount() {
        context.pm.getHotelAuthPage().createAccount();
    }

    // ***************** Then steps ***************** //


}
