package uiTests.pages.eShop;

import org.openqa.selenium.By;
import uiTests.pages.BasePage;
import uiTests.steps.TestContext;

public class EshopLoginPage extends BasePage {

    private final By NoAccountLinkLocator = By.linkText("No account? Create one here");
    private final By createAccountOptionLocator = By.xpath("//div[@class='no-account']/a[contains(.,'No account? Create one here')]");
    private final By titleInputLocator = By.xpath("//label[contains(.,'Mr.')]");
    private final By firstNameInputLocator = By.id("field-firstname");
    private final By lastNameInputLocator = By.id("field-lastname");
    private final By randomEmailInputLocator = By.id("field-email");
    private final By passwordInputLocator = By.id("field-password");
    private final By dataPrivacyCheckboxLocator = By.xpath("//input[@name='customer_privacy']");
    private final By dataTermConditionsCheckboxLocator = By.xpath("//input[@name='psgdpr']");
    private final By saveButtonLocator = By.xpath("//button[contains(.,'Save')]");

    public EshopLoginPage(TestContext context){super(context);}

    public void clickNoAccountLink() {
        this.clickWebElement(NoAccountLinkLocator);
    }

    public void clickCreateAccount() {
        clickWebElement(createAccountOptionLocator);
    }

    public void createNewConsumerDetails(String firstName, String surname) {
        clickWebElement(titleInputLocator);
        sendKeysToWebElement(firstNameInputLocator, firstName);
        sendKeysToWebElement(lastNameInputLocator, surname);
        context.email = "test" + getRandomNumber() + "@eshop.com";
        sendKeysToWebElement(randomEmailInputLocator, context.email);
        sendKeysToWebElement(passwordInputLocator, "Pass123");
        clickWebElementAction(dataPrivacyCheckboxLocator);
        clickWebElementAction(dataTermConditionsCheckboxLocator);
    }

    public void pressSave() {
        clickWebElement(saveButtonLocator);
    }
}


