package uiTests.steps;

import org.openqa.selenium.WebDriver;
import uiTests.pages.PageManager;

import java.util.Properties;

public class TestContext {

    public WebDriver driver;
    public Properties configProperties;
    public PageManager pm;

    public String email;
    public String password;
    public String orderReference;
    public String orderTotal;
    public String orderHistoryStatus;
    public String orderHistoryPrice;
}
