package uiTests.pages.eShop;

import uiTests.pages.BasePage;
import uiTests.steps.TestContext;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class EShopOrderHistoryPage extends BasePage {

    // Locators
    private final By orderTableLocator = By.xpath("//*[@id='content']/table[contains(@class,'table')]/tbody/tr");

    public EShopOrderHistoryPage(TestContext context) {
        super(context);
    }


    public void validateOrderInOrderHistory() {
        // Wait for order table rows to be visible
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(orderTableLocator));

        // Define locators for first row elements
        By firstRowThLocator = By.xpath("(//*[@id='content']/table[contains(@class,'table')]/tbody/tr)[1]//th");
        By orderStatusSpanLocator = By.xpath("(//*[@id='content']/table[contains(@class,'table')]/tbody/tr)[1]//td/span");
        By orderPriceTdLocator = By.xpath("(//*[@id='content']/table[contains(@class,'table')]/tbody/tr)[1]//td");

        // Get order reference from first row
        String orderRef = findElement(firstRowThLocator).getText().replaceAll("\\s", "");
        Assertions.assertEquals(context.orderReference.replaceAll("\\s", ""), orderRef, "Order reference does not exist ...");

        // Get order status and price
        context.orderHistoryStatus = findElements(orderStatusSpanLocator).get(0).getText();
        context.orderHistoryPrice = findElements(orderPriceTdLocator).get(1).getText();
    }

    public void validateStatusInOrderHistory() {
        Assertions.assertEquals( "Awaiting check payment", context.orderHistoryStatus , "Order status does not match ...");
    }

    public void validateAmountInOrderHistory() {
        Assertions.assertEquals( "€143.60", context.orderHistoryPrice, "Order amount does not match ...");
    }
}

