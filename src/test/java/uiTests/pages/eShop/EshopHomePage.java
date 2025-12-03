package uiTests.pages.eShop;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import uiTests.pages.BasePage;
import uiTests.steps.TestContext;

public class EshopHomePage extends BasePage {

    private final By singInLinkLocator = By.xpath("//span[text()='Sign in']");
    private final By NoAccountLinkLocator = By.linkText("No account? Create one here");
    private final By loggedInUserSectionLocator = By.xpath("//div[@class='user-info' and contains(.,'Sign out')]");

    public EshopHomePage(TestContext context) {
        super(context);
    }

    public void loadHomePage() {
        driver.manage().window().maximize();
        driver.get(context.configProperties.getProperty("eShopUrl"));
    }

    public void clickSignInLink() {
        this.clickWebElement(singInLinkLocator);
    }


    public void verifyUserIsLoggedIn() {
        try{
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(loggedInUserSectionLocator));
            Assertions.assertTrue(element.isDisplayed(),"Logged in user section not visible ...");
        }catch(Exception e){
            this.driver.navigate().refresh(); // due to stale element exception potentially
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(loggedInUserSectionLocator));
            Assertions.assertTrue(element.isDisplayed(),"Logged in user section not visible ...");
        }


    }
}
