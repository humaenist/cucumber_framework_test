package uiTests.steps.hotel;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import uiTests.steps.TestContext;

public class HotelOrderPageSteps {

    private final TestContext context;
    public HotelOrderPageSteps(TestContext context) {
        this.context = context;
    }

    // ***************** Given steps ***************** //


    // ***************** When steps ***************** //

    @When("The user confirms the business terms and conditions")
    public void theUserConfirmsTheBusinessTermsAndConditions() {
        context.pm.getHotelOrderPage().acceptTermsOfService();
    }

    @When("The user clicks payment by bank account")
    public void theUserClicksPaymentByBankAccount() {
        context.pm.getHotelOrderPage().payByBankAccount();
    }


    // ***************** Then steps ***************** //


}
