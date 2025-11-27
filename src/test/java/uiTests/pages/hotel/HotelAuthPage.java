package uiTests.pages.hotel;

import org.openqa.selenium.By;
import uiTests.pages.BasePage;
import uiTests.steps.TestContext;

public class HotelAuthPage extends BasePage {


    By emailInputLocator = By.id("email_create");
    By submitCreateButtonLocator = By.id("SubmitCreate");


    public HotelAuthPage(TestContext context) {
        super(context);
    }

    // ******************  Methods section

    public void createAccount() {
        context.email = "test" + this.getRandomNumber() + "@cl.cz";
        this.sendKeysToWebElement(emailInputLocator, context.email);
        this.clickWebElement(submitCreateButtonLocator);
    }
}
