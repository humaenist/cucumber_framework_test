package uiTests.pages.hotel;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import uiTests.pages.BasePage;
import uiTests.steps.TestContext;

public class HotelOrderConfirmationPage extends BasePage {
    public HotelOrderConfirmationPage(TestContext context) {
        super(context);
    }


    private final By orderConfirmationLocator = By.className("alert-success");


    public void verifyOrderConfirmationAlertDisplayed(){
        try{
            wait.until(ExpectedConditions.visibilityOfElementLocated(orderConfirmationLocator));
        }catch(Exception e){
            Assertions.fail("Order confirmation alert not displayed");
        }
    }

}
