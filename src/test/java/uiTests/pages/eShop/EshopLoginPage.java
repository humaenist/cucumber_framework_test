package uiTests.pages.eShop;

import org.openqa.selenium.By;
import uiTests.pages.BasePage;
import uiTests.steps.TestContext;

public class EshopLoginPage extends BasePage {

    private final By NoAccountLinkLocator = By.linkText("No account? Create one here");

    public EshopLoginPage(TestContext context){super(context);}

    public void clickNoAccountLink() {
        this.clickWebElement(NoAccountLinkLocator);
    }
}


