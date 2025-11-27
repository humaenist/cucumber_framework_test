package uiTests.pages.hotel;

import org.openqa.selenium.By;
import uiTests.pages.BasePage;
import uiTests.steps.TestContext;

public class HotelHomePage extends BasePage {


    private final By singInLinkLocator = By.cssSelector("a.user_login");
    // private final By singInLinkLocator = By.xpath("//span[text()='Sign in']");


    public HotelHomePage(TestContext context) {
        super(context);
    }


    // ******************  Methods section

    public void loadHomePage() {
        driver.manage().window().maximize();
        driver.get(context.configProperties.getProperty("hotelUrl"));
    }

    public void clickSignInLink() {
        this.clickWebElement(singInLinkLocator);
    }
}
