package uiTests.pages.hotel;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import uiTests.pages.BasePage;
import uiTests.steps.TestContext;

public class HotelMyAccountPage extends BasePage {
    public HotelMyAccountPage(TestContext context) {
        super(context);
    }

    private final By alertMessageLocator = By.xpath("//p[contains(.,'Your account has been created.')]");
    private final By myAddressLinkLocator = By.xpath("//span[text()='My addresses']");
    private final By addNewAddressLinkLocator = By.xpath("//a[@title='Add an address']");

    // ******************  Methods section

    public void validateAccountCreation(){
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(alertMessageLocator));
        } catch (Exception e) {
            Assertions.fail("User has not been created.");
        }
    }

    public void clickMyAddressLink() {
        this.clickWebElement(myAddressLinkLocator);
    }

    public void clickAddNewAddressLink() {
        this.clickWebElement(addNewAddressLinkLocator);
    }

}
