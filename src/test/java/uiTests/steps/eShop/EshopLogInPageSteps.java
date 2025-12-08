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

    @When("^The user selects Create an account in eshop$")
    public void theUserSelectsCreateAnAccount() {
        context.pm.getEshopLoginPage().clickCreateAccount();
    }

    @When("^The user fills in the registration form with first name \"(.*)\" and surname \"(.*)\" in eshop$")
    public void theUserFillsInRegistrationWithFirstNameAndSurnameInEshop(String firstName, String surname){
        context.pm.getEshopLoginPage().createNewConsumerDetails(firstName, surname);
    }

    @When("^The user press save in eshop$")
    public void theUserPressSaveInEshop(){
        context.pm.getEshopLoginPage().pressSave();
    }

// **************************** Then Steps ************************** //
}
