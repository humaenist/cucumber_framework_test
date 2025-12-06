package uiTests.pages.eShop;

import uiTests.pages.BasePage;
import uiTests.steps.TestContext;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class EShopProductPage extends BasePage {

    // Locators
    private final By discount20PercentLocator = By.xpath("//span[contains(.,'Save 20%')]");
    private final By sizeSelectLocator = By.xpath("//select[@id='group_1' and @aria-label='Size']");
    private final By addToCartButtonLocator = By.xpath("//button[@data-button-action='add-to-cart']");
    private final By qtyUpLocator = By.xpath("//button[contains(@class, 'bootstrap-touchspin-up')]");

    public EShopProductPage(TestContext context) {
        super(context);
    }


    public void verifyTheDiscount20Percent() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(discount20PercentLocator));
        Assertions.assertTrue(findElement(discount20PercentLocator).isDisplayed(),"Discount 20% not present ...");
    }

    public void chooseSize(String size) {
        clickWebElement(sizeSelectLocator);
        Select selector = new Select(findElement(sizeSelectLocator));
        selector.selectByVisibleText(size);
    }

    public void enterQtyOfProduct(String qty)  {
        wait.until(ExpectedConditions.elementToBeClickable(qtyUpLocator));
        for (int i = 0; i < Integer.parseInt(qty); i++) {
            findElement(qtyUpLocator).click();
            ThreadSleep(500);
        }
    }

    public void addToCart() {
        clickWebElement(addToCartButtonLocator);
    }

}

