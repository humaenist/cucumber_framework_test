package uiTests.steps.eShop;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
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


    // **************************** Then Steps ************************** //

    @Then("The user is on the home page logged in")
    public void theUserIsOnTheHomePageLoggedIn(){
        context.pm.getEshopHomePage().verifyUserIsLoggedIn();
    }
}
