package uiTests.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import uiTests.steps.TestContext;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected TestContext context;

    public BasePage(TestContext context) {
        this.context = context;
        this.driver = context.driver;
        this.wait = new WebDriverWait(this.driver, java.time.Duration.ofSeconds(30));
    }


}
