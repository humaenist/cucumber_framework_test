package uiTests.steps.eShop;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import uiTests.steps.TestContext;

public class EshopHomePageSteps {
    private final TestContext context;

    public EshopHomePageSteps(TestContext context){
        this.context = context;
    }

    // **************************** Given Steps ************************** //

    @Given("The user loaded the eshop main page")
    public void theUserLoadedTheEshopMainPage(){
        context.pm.getEshopHomePage().loadHomePage();
    }

    // **************************** When Steps ************************** //

    @When("The user clicks Sign in link")
    public void theUserClicksSignInLink(){
        context.pm.getEshopHomePage().clickSignInLink();
    }

    @When("The user clicks on No account Create one here")
    public void theUserClicksOnNoAccountLink(){
        context.pm.getEshopHomePage().clickNoAccountLink();
    }

    // **************************** Then Steps ************************** //
}
