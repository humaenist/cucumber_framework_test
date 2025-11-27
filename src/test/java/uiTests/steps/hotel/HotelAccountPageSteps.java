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

        @When("The user press register")
        public void theUserPressRegister() {
            context.pm.getHotelAccountPage().clickRegister();
        }

        // ***************** Then steps ***************** //



}
