package uiTests.pages.eShop;

import uiTests.pages.BasePage;
import uiTests.steps.TestContext;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class EShopShoppingCartPage extends BasePage {

    // Locators
    private final By checkoutButtonLocator = By.xpath("//a[contains(.,'Proceed to checkout')]");

    public EShopShoppingCartPage(TestContext context) {
        super(context);
    }



    public void pressCheckout() {
        try {
            clickWebElement(checkoutButtonLocator);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            wait.withTimeout(Duration.ofSeconds(5)).until(ExpectedConditions.urlContains("controller=order"));
        } catch (WebDriverException e){
            clickWebElement(checkoutButtonLocator);
            wait.until(ExpectedConditions.urlContains("controller=order"));
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
    }

}

