package uiTests.pages.eShop;

import uiTests.pages.BasePage;
import uiTests.steps.TestContext;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class EShopOrderPage extends BasePage {

    // Locators
    private final By continueAddressButtonLocator = By.xpath("//button[@name='confirm-addresses' and contains(text(),'Continue')]");
    private final By continueDeliveryButtonLocator = By.xpath("//button[@name='confirmDeliveryOption' and contains(text(),'Continue')]");
    private final By payByCheckRadioButtonLocator = By.id("payment-option-1");
    private final By termAndConditionsCheckboxLocator = By.id("conditions_to_approve[terms-and-conditions]");
    private final By placeOrderButtonLocator = By.xpath("//button[contains(.,'Place order')]");
    private final By orderConfirmationTitleLocator = By.xpath("//h3[contains(.,'Your order is confirmed')]");
    private final By orderAmountLocator = By.xpath("//li[contains(.,'Payment amount.')]/span[@class='price']/strong");
    private final By orderReferenceLocator = By.id("order-reference-value");

    public EShopOrderPage(TestContext context) {
        super(context);
    }



    public void pressContinueAddress() {
        clickWebElement(continueAddressButtonLocator);
    }

    public void pressContinueDelivery() {
        clickWebElement(continueDeliveryButtonLocator);
    }

    public void payByCheckOption() {
        wait.until(ExpectedConditions.presenceOfElementLocated(payByCheckRadioButtonLocator));
        findElement(payByCheckRadioButtonLocator).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(termAndConditionsCheckboxLocator));
        findElement(termAndConditionsCheckboxLocator).click();
        clickWebElement(placeOrderButtonLocator);
    }

    public void takeScreenshotOfTheOrder() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderConfirmationTitleLocator));
        context.orderReference = findElement(orderReferenceLocator).getText().substring(16);
        context.orderTotal = findElement(orderAmountLocator).getText();
        takeScreenshot();
    }
}

