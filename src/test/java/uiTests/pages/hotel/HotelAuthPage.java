package uiTests.pages.hotel;

import org.openqa.selenium.By;
import uiTests.pages.BasePage;
import uiTests.steps.TestContext;

public class HotelAuthPage extends BasePage {


    By emailInputLocator = By.id("email_create");
    By submitCreateButtonLocator = By.id("SubmitCreate");
    By emailRegisteredLocator = By.id("email");
    By passwordRegisteredLocator = By.id("passwd");
    By submitSignInButtonLocator = By.id("SubmitLogin");


    public HotelAuthPage(TestContext context) {
        super(context);
    }

    // ******************  Methods section

    public void createAccount() {
        context.email = "test" + this.getRandomNumber() + "@cl.cz";
        this.sendKeysToWebElement(emailInputLocator, context.email);
        this.clickWebElement(submitCreateButtonLocator);
    }

    public void signIn() {
        this.sendKeysToWebElement(emailRegisteredLocator, context.configProperties.getProperty("hotelUserEmail"));
        this.sendKeysToWebElement(passwordRegisteredLocator, context.configProperties.getProperty("hotelUserPassword"));
        this.clickWebElement(submitSignInButtonLocator);
    }

    public void loginUserInSystem(){
        this.sendKeysToWebElement(emailRegisteredLocator, context.email);
        this.sendKeysToWebElement(passwordRegisteredLocator, context.password);
        this.clickWebElement(submitSignInButtonLocator);
    }

}
