package uiTests.pages.hotel;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import uiTests.pages.BasePage;
import uiTests.steps.TestContext;

import java.util.List;

public class HotelResultsPage extends BasePage {
    public HotelResultsPage(TestContext context) {
        super(context);
    }


    private final By bookNowLocator = By.xpath("//span[text()='Book Now']"); // By.xpath("(//span[text()='Book Now'])[1]")
    private final By proceedToCheckoutLocator = By.xpath("//span[contains(.,'Proceed to checkout')]");


    public void verifyHotelResultsAreDisplayed(){
        try{
            wait.until(ExpectedConditions.urlContains("14-the-hotel-prime"));
        }catch(Exception e){
            Assertions.fail("The Hotel Prime is not in url ...");
        }
        boolean cond1 = driver.getPageSource().contains("Delux Rooms");
        boolean cond2 = driver.getPageSource().contains("Executive Rooms");
        boolean cond3 = driver.getPageSource().contains("luxury Rooms");
        boolean cond4 = driver.getPageSource().contains("General Rooms");
        // we validate if at least one room is found
        Assertions.assertTrue( cond1 || cond2 || cond3 || cond4 ,"No proper rooms found ...");
    }

    public void selectBookNowTheFirstHotel() {
        this.clickWebElement(bookNowLocator);
        // List<WebElement> elements = this.findElements(bookNowLocator);
        // elements.getFirst().click();

    }

    public void proceedToCheckout() {
        this.clickWebElement(proceedToCheckoutLocator);
    }

}
