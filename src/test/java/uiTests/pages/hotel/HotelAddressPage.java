package uiTests.pages.hotel;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import uiTests.pages.BasePage;
import uiTests.steps.TestContext;

import java.util.List;

public class HotelAddressPage extends BasePage {

    // Locators
    private final By address1InputLocator = By.id("address1");
    private final By zipCodeInputLocator = By.id("postcode");
    private final By cityInputLocator = By.id("city");
    private final By phoneInputLocator = By.id("phone");
    private final By mobileInputLocator = By.id("phone_mobile");
    private final By aliasNameInputLocator = By.xpath("//div[@id='adress_alias']/input");
    private final By submitAddressButtonLocator = By.id("submitAddress");
    private final By addressesListLocator = By.xpath("//div[@class='col-xs-12 col-sm-12 address']");
    private final By namesListLocator = By.xpath("//span[@class='address_name']");

    public HotelAddressPage(TestContext context) {
        super(context);
    }


    public void fillInAddressForm() {
        this.sendKeysToWebElement(address1InputLocator, "Street 123");
        this.sendKeysToWebElement(cityInputLocator, "Krakow");
        this.sendKeysToWebElement(zipCodeInputLocator, "60600");
        this.sendKeysToWebElement(phoneInputLocator, "123456");
        this.sendKeysToWebElement(mobileInputLocator, "654321");
        this.sendKeysToWebElement(aliasNameInputLocator, "myFirstAddress");
    }

    public void clickSaveAddressButton() {
        this.clickWebElement(submitAddressButtonLocator);
    }

    public void validateAddresses() {
        List<WebElement> addressesList = findElements(addressesListLocator);
        List<WebElement> namesList = findElements(namesListLocator);

        try {
            wait.until(ExpectedConditions.visibilityOf(addressesList.get(addressesList.size() - 1)));
            Assertions.assertEquals(1, addressesList.size(), "Address count does not match.");
        } catch (Exception e) {
            Assertions.fail("Address is not visible.");
        }
        try {
            wait.until(ExpectedConditions.visibilityOf(namesList.get(namesList.size() - 2)));
            wait.until(ExpectedConditions.visibilityOf(namesList.get(namesList.size() - 1)));
            Assertions.assertEquals(2, namesList.size(), "Names count does not match.");
            Assertions.assertEquals("Alex", namesList.get(0).getText(), "Name does not match.");
            Assertions.assertEquals("Bolt", namesList.get(1).getText(), "Surname does not match.");
        } catch (Exception e) {
            Assertions.fail("Name details are not visible.");
        }


    }
}
