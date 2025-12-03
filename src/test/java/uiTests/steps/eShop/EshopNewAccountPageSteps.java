package uiTests.steps.eShop;


import io.cucumber.java.en.When;
import uiTests.steps.TestContext;

public class EshopNewAccountPageSteps {

    private final TestContext context;

    public EshopNewAccountPageSteps(TestContext context) {

        this.context = context;
    }

    // **************************** Given Steps ************************** //


    // **************************** When Steps ************************** //
    @When("The user fills in the registration form in eshop")
    public void theUserFillsInTheRegistrationFormInEshop () {
        context.pm.getEshopNewAccountPage().fillInForm();
    }

    @When("The user press Save")
    public void theUserPressSave () {
        context.pm.getEshopNewAccountPage().pressSaveButton();
    }


    // **************************** Then Steps ************************** //
}


