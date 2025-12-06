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
    private final By userNameLinkLocator = By.xpath("//div[@class='user-info']/a[@class='account']");
    private final By emailInputLocator = By.id("field-email");
    private final By passwordInputLocator = By.id("field-password");
    private final By loginButtonLocator = By.id("submit-login");
    private final By hummingbirdPrintedSweaterProductLocator = By.xpath("//h3/a[contains(.,'Hummingbird printed sweater')]");
    private final By myStoreLogoLocator = By.id("_desktop_logo");

    public EshopHomePage(TestContext context) {
        super(context);
    }

    public void loadHomePage() {
        showOnSecondScreen();
        driver.manage().window().maximize();
        driver.get(context.configProperties.getProperty("eShopUrl"));
    }

    public void clickSignInLink() {
        this.clickWebElement(singInLinkLocator);
    }

    public void signInToEShop() {
        driver.navigate().refresh();
        clickSignInLink();
        sendKeysToWebElement(emailInputLocator, context.configProperties.getProperty("eShopUserEmail"));
        sendKeysToWebElement(passwordInputLocator, context.configProperties.getProperty("eShopUserPassword"));
        clickWebElement(loginButtonLocator);
    }

    public void signInToEShop(String email) {
        driver.navigate().refresh();
        clickSignInLink();
        sendKeysToWebElement(emailInputLocator, email);
        sendKeysToWebElement(passwordInputLocator, "Pass123");
        clickWebElement(loginButtonLocator);
    }

    public void goToMainPage() {
        clickWebElement(myStoreLogoLocator);
    }

    public void pressUserNameInLogin() {
        clickWebElement(userNameLinkLocator);
    }

    public void selectProduct() {
        clickWebElement(hummingbirdPrintedSweaterProductLocator);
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
