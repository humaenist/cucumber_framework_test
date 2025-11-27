package uiTests.steps.hotel;

import io.cucumber.java.en.When;
import uiTests.steps.TestContext;

public class HotelAccountPageSteps {



        private final TestContext context;

        public HotelAccountPageSteps(TestContext context) {
            this.context = context;
        }

        // ***************** Given steps ***************** //


        // ***************** When steps ***************** //

        @When("The user fills in the registration form")
        public void theUserFillsInTheRegistrationForm() {
            context.pm.getHotelAccountPage().fillFirstAndLastNameAndPassword();
        }

    @When("The user fills in first name {string} and surname {string} with password {string}")
    public void theUserFillsFirstNameAndSurnameWithPassword(String firstName, String surname, String password) {
        context.pm.getHotelAccountPage().fillFirstAndLastNameAndPassword(firstName, surname, password);
    }



        @When("The user press register")
        public void theUserPressRegister() {
            context.pm.getHotelAccountPage().clickRegister();
        }

        // ***************** Then steps ***************** //



}
