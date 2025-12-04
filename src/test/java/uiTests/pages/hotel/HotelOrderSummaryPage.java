package uiTests.pages.hotel;

import org.openqa.selenium.By;
import uiTests.pages.BasePage;
import uiTests.steps.TestContext;

public class HotelOrderSummaryPage extends BasePage {
    public HotelOrderSummaryPage(TestContext context) {
        super(context);
    }


    private final By confirmOrderButtonLocator = By.xpath("//span[contains(.,'I confirm my order')]");


    public void confirmOrder() {
        this.clickWebElement(confirmOrderButtonLocator);
    }

}
