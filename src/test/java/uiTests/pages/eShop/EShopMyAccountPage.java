package uiTests.pages.eShop;

import uiTests.pages.BasePage;
import uiTests.steps.TestContext;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class EShopMyAccountPage extends BasePage {

    // Locators
    private final By address1InputLocator = By.id("field-address1");
    private final By cityInputLocator = By.id("field-city");
    private final By zipCodeInputLocator = By.id("field-postcode");
    private final By saveAddressButtonLocator = By.xpath("//button[contains(.,'Save')]");
    private final By firstAddressButtonLocator = By.id("address-link");
    private final By addressButtonLocator = By.id("addresses-link");
    private final By createAddressLinkLocator = By.xpath("//div[@class='addresses-footer']//span[contains(.,'Create new address')]");
    private final By addressConfirmationMessageLocator = By.xpath("//li[contains(.,'Address successfully added!')]");
    private final By addressDeletionMessageLocator = By.xpath("//li[contains(.,'Address successfully deleted!')]");
    private final By addressListLocator = By.xpath("//div[@class='col-lg-4 col-md-6 col-sm-6']//article[contains(@id,'address-')]/div[@class='address-body']");
    private final By deleteAddressListLocator = By.xpath("//div[@class='address-footer']/a[@data-link-action='delete-address']");
    private final By deleteAddressButtonsLocator = By.xpath("//span[text()='Delete']");
    private final By orderHistoryOptionLocator = By.xpath("//span[contains(.,'Order history and details')]");
    private final By deleteButtonLocator = By.xpath("(//div[@class='address-footer']/a[@data-link-action='delete-address'])[2]");

    public EShopMyAccountPage(TestContext context) {
        super(context);
    }

    public void fillsDetailsIntoNewAddress() {
        sendKeysToWebElement(address1InputLocator, "123 Test Home Street");
        sendKeysToWebElement(zipCodeInputLocator, "12345");
        sendKeysToWebElement(cityInputLocator, "London");
    }

    public void saveNewAddress() {
        clickWebElement(saveAddressButtonLocator);
    }

    public void pressFirstAddressButton() {
        clickWebElement(firstAddressButtonLocator);
    }

    public void pressAddressButton() {
        clickWebElement(addressButtonLocator);
    }

    public void pressCreateAddressLink() {
        clickWebElement(createAddressLinkLocator);
    }

    public void pressDeleteAddress(int addressPosition) {
        List<WebElement> deleteAddressList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(deleteAddressListLocator));
        wait.until(ExpectedConditions.elementToBeClickable(deleteAddressList.get(addressPosition)));
        clickWebElement(deleteButtonLocator);
    }

    public void validateAddedFirstAddress() {
        List<WebElement> addressList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(addressListLocator));
        int addressCount = addressList.size();
        wait.until(ExpectedConditions.elementToBeClickable(addressList.get(0)));
        Assertions.assertEquals( 1,addressCount, "Address count does not match ...");
    }

    public void validateAddressDeleted() {
        WebElement element  = wait.until(ExpectedConditions.elementToBeClickable(addressDeletionMessageLocator));
        Assertions.assertTrue(element.isDisplayed(), "Deletion confirmation message missing ...");
    }

    public void validateFirstAddressDetails() {
        List<WebElement> addressList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(addressListLocator));
        wait.until(ExpectedConditions.elementToBeClickable(addressList.get(0)));
        Assertions.assertTrue(addressList.get(0).getText().contains("Johny"), "FirstName does not match ...");
        Assertions.assertTrue(addressList.get(0).getText().contains("Test"),"Surname does not match ...");
        Assertions.assertTrue(addressList.get(0).getText().contains("123 Test Home Street"),"Address does not match ...");
        Assertions.assertTrue(addressList.get(0).getText().contains("12345"),"ZipCode does not match ...");
        Assertions.assertTrue(addressList.get(0).getText().contains("London"),"City does not match ...");
    }

    public void validateAddressConfirmation() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(addressConfirmationMessageLocator));
        Assertions.assertTrue(element.isDisplayed(),"Address confirmation message not displayed ...");
    }

    public void pressOrderHistory() {
        clickWebElement(orderHistoryOptionLocator);
    }

    public void deleteAllAddressesButFirstOne() {
        List<WebElement> deleteAddressButtons = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(deleteAddressButtonsLocator));
        for (int i = deleteAddressButtons.size() - 1; i > 0; i--) {
            By deleteButtonLocator = By.xpath("(//span[text()='Delete'])["+(i+1)+"]");
            clickWebElement(deleteButtonLocator);
            wait.until(ExpectedConditions.visibilityOfElementLocated(addressDeletionMessageLocator));
            driver.navigate().refresh();
        }
    }
}

