package uiTests.pages.hotel;

import org.openqa.selenium.By;
import uiTests.pages.BasePage;
import uiTests.steps.TestContext;

public class HotelOrderPage extends BasePage {
    public HotelOrderPage(TestContext context) {
        super(context);
    }


    private final By termsOfServiceLocator = By.id("uniform-cgv");
    private final By paymentByBankAccountLocator = By.className("bankwire");


    public void acceptTermsOfService() {
        this.clickWebElement(termsOfServiceLocator);
    }

    public void payByBankAccount() {
        this.clickWebElement(paymentByBankAccountLocator);
    }
}
