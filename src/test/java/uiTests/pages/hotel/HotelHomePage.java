package uiTests.pages.hotel;

import uiTests.pages.BasePage;
import uiTests.steps.TestContext;

public class HotelHomePage extends BasePage {

    public HotelHomePage(TestContext context) {
        super(context);
    }

    public void loadHomePage() {
        this.showOnSecondScreen();
        driver.manage().window().maximize();
        driver.get(context.configProperties.getProperty("hotelUrl"));
    }

}
