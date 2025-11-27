package uiTests.pages.hotel;

import org.openqa.selenium.By;
import uiTests.pages.BasePage;
import uiTests.steps.TestContext;

public class HotelAccountPage extends BasePage {
    public HotelAccountPage(TestContext context) {
        super(context);
    }

    private final By firstNameLocator = By.id("customer_firstname");
    private final By lastNameLocator = By.id("customer_lastname");
    private final By passwordLocator = By.id("passwd");
    private final By registerButtonLocator = By.id("submitAccount");

    // ******************  Methods section

    public void fillFirstAndLastNameAndPassword() {
        this.sendKeysToWebElement(firstNameLocator, "Alex");
        this.sendKeysToWebElement(lastNameLocator, "Bolt");
        context.password = "heslo";
        this.sendKeysToWebElement(passwordLocator, context.password);
    }


    public void fillFirstAndLastNameAndPassword(String firstName, String lastName, String password) {
        this.sendKeysToWebElement(firstNameLocator, firstName);
        this.sendKeysToWebElement(lastNameLocator, lastName);
        context.password = password;
        this.sendKeysToWebElement(passwordLocator, context.password);
    }


    public void clickRegister() {
        this.clickWebElement(registerButtonLocator);
    }
}
