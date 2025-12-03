package uiTests.pages.eShop;

import org.openqa.selenium.By;
import uiTests.pages.BasePage;
import uiTests.steps.TestContext;

public class EshopHomePage extends BasePage {

    private final By singInLinkLocator = By.xpath("//span[text()='Sign in']");
    private final By NoAccountLinkLocator = By.linkText("No account? Create one here");

    public EshopHomePage(TestContext context){super(context);}

    public void loadHomePage(){
        driver.manage().window().maximize();
        driver.get(context.configProperties.getProperty("eShopUrl"));
    }

    public void clickSignInLink() {
        this.clickWebElement(singInLinkLocator);
    }
}
