package uiTests.steps.hotel;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import uiTests.steps.TestContext;

import java.net.MalformedURLException;

public class HotelHomePageSteps {

    private final TestContext context;

    public HotelHomePageSteps(TestContext context) {
        this.context = context;
    }


    // ***************** Given steps ***************** //

    @Given("The user went to main hotel page")
    public void theUserWentToMainHotelPage() {
        //context.pm.getHotelHomePage().loadHomePage();
        this.theUserLoadedTheHotelMainPage();
    }

    @Given("The user loaded the hotel main page")
    public void theUserLoadedTheHotelMainPage(){
        context.pm.getHotelHomePage().loadHomePage();

    }

    @Given("The user clicked Sign in button")
    public void theUserClickedSignInButton() {
        // context.pm.getHotelHomePage().clickSignInLink();
        this.theUserClicksSignInButton();
    }

    @Given("The user logged out the hotel system")
    public void theUserLoggedOutTheHotelSystem() {
        context.pm.getHotelHomePage().logOutUser();
    }

    @Given("The user logged in the hotel system")
    public void theUserLoggedInTheHotelSystem() {
        context.pm.getHotelHomePage().clickSignInLink();
        context.pm.getHotelAuthPage().loginUserInSystem();
    }

    // ***************** When steps ***************** //

    @When ("The user enters checkIn and checkOut dates")
    public void theUserEntersCheckInAndCheckOutDates() {
        context.pm.getHotelHomePage().enterCheckInAndCheckOutDate();
    }


    @When ("The user enters hotel location {string} and hotel name {string}")
    public void theUserEntersHotelLocation(String hotelLocation, String hotelName) {
        context.pm.getHotelHomePage().enterHotelLocationAndHotelName(hotelLocation, hotelName);
    }

    @When("The user clicks Sign in button")
    public void theUserClicksSignInButton() {
        context.pm.getHotelHomePage().clickSignInLink();
    }


    @When("The user clicks search for hotel")
    public void TheUserClicksSearchForHotel() {
        context.pm.getHotelHomePage().clickSearchNow();
    }


    // ***************** Then steps ***************** //



}
