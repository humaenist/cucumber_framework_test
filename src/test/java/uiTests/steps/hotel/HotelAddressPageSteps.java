package uiTests.steps.hotel;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import uiTests.steps.TestContext;

public class HotelAddressPageSteps {

    private final TestContext context;

    public HotelAddressPageSteps(TestContext context) {
        this.context = context;
    }

    // ******************  Given section


    // ******************  When section

    @When("The user fills in the new address details into the form")
    public void theUserFillsInNewAddressDetailsIntoForm(){
        context.pm.getHotelAddressPage().fillInAddressForm();
    }

    @When("The user saves the new address form")
    public void theUserSavesNewAddressForm(){
        context.pm.getHotelAddressPage().clickSaveAddressButton();
    }




    // ******************  Then section


    @Then("The user should see new address added to the list")
    public void theUserShouldSeeNewAddressAddedToList(){
        context.pm.getHotelAddressPage().validateAddresses();
    }

}
