package uiTests.pages.eShop;

import org.openqa.selenium.By;
import uiTests.pages.BasePage;
import uiTests.steps.TestContext;

public class EshopNewAccountPage extends BasePage {


    private final By titleInputLocator = By.xpath("//label[contains(.,'Mr.')]");
    private final By firstNameInputLocator = By.id("field-firstname");
    private final By lastNameInputLocator = By.id("field-lastname");
    private final By randomEmailInputLocator = By.id("field-email");
    private final By passwordInputLocator = By.id("field-password");
    private final By dataPrivacyCheckboxLocator = By.xpath("//input[@name='customer_privacy']");
    private final By dataTermConditionsCheckboxLocator = By.xpath("//input[@name='psgdpr']");
    private final By saveButtonLocator = By.xpath("//button[contains(.,'Save')]");


    public EshopNewAccountPage(TestContext context) {
        super(context);
    }

    public void fillInForm(){
        clickWebElement(titleInputLocator);
        sendKeysToWebElement(firstNameInputLocator, "Jan");
        sendKeysToWebElement(lastNameInputLocator, "Novak");
        context.email = "test" + getRandomNumber() + "@eshop.com";
        sendKeysToWebElement(randomEmailInputLocator, context.email);
        sendKeysToWebElement(passwordInputLocator, "Pass123");
        clickWebElementAction(dataPrivacyCheckboxLocator);
        clickWebElementAction(dataTermConditionsCheckboxLocator);
    }

    public void pressSaveButton(){
        this.clickWebElement(saveButtonLocator);
    }
}