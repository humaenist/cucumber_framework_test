package uiTests.steps.eShop;

import io.cucumber.java.en.When;
import uiTests.steps.TestContext;

public class EshopLogInPageSteps {

    private final TestContext context;

    public EshopLogInPageSteps(TestContext context){
        this.context = context;
    }

    // **************************** Given Steps ************************** //


    // **************************** When Steps ************************** //


    @When("The user clicks on No account Create one here")
    public void theUserClicksOnNoAccountLink(){
        context.pm.getEshopLoginPage().clickNoAccountLink();
    }

// **************************** Then Steps ************************** //
}
