package uiTests.pages;

import org.openqa.selenium.Point;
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


    public void showOnSecondScreen() {
        if (context.configProperties.getProperty("showOnSecondScreen").equals("true")) {
            Point point = new Point(-2000, 0);
            driver.manage().window().setPosition(point);
        }
    }


}
