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

    @Given("^The user pressed username in the main page of the eshop$")
    public void theUserPressedUsernameInTheEShopMainPage() {
        context.pm.getEshopHomePage().pressUserNameInLogin();
    }

    @Given("^The user Signed in to eshop$")
    public void theUserSignInToEShopMainPage() {
        context.pm.getEshopHomePage().signInToEShop(context.email);
    }

    @Given("^The existing user Signed in to eshop$")
    public void theExistingUserSignInToEShopMainPage() {
        context.pm.getEshopHomePage().signInToEShop();
    }

    @Given("^The user went to main page in eshop$")
    public void theUserWentToMainPage() {
        context.pm.getEshopHomePage().goToMainPage();
    }

    // **************************** When Steps ************************** //

    @When("The user clicks Sign in link")
    public void theUserClicksSignInLink(){
        context.pm.getEshopHomePage().clickSignInLink();
    }

    @When("^The user clicks Sign in button in eshop$")
    public void theUserClicksSignInButton() {
        context.pm.getEshopHomePage().clickSignInLink();
    }

    @When("^The user selects a Hummingbird Printed Sweater for purchase in eshop$")
    public void theUserSelectsHummingbirdPrintedSweaterForPurchase() {
        context.pm.getEshopHomePage().selectProduct();
    }

    // **************************** Then Steps ************************** //

    @Then("The user is on the home page logged in")
    public void theUserIsOnTheHomePageLoggedIn(){
        context.pm.getEshopHomePage().verifyUserIsLoggedIn();
    }

    @Then("^The user should see the account logged in on eshop home page$")
    public void theUserShouldSeeTheAccountLoggedInOnEshopHomePage() {
        context.pm.getEshopHomePage().verifyUserIsLoggedIn();
    }
}
