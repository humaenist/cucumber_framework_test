package uiTests.pages;

import org.apache.maven.surefire.shared.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import uiTests.steps.TestContext;

import java.io.File;
import java.io.IOException;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Random;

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

    protected void ThreadSleep(int time) {
        try {
            Thread.sleep(time);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void clickWebElement(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            element.click();
        } catch (WebDriverException e) {
            throw new Error("Element click failed ...");
        }
    }

    protected void clickWebElementAction(By locator) {
        try {
            WebElement webElement = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            Actions action = new Actions(driver);
            action.moveToElement(webElement).click().perform();
        } catch (WebDriverException e) {
            throw new Error("Element click failed ...");
        }
    }


    protected void sendKeysToWebElement(By locator, String text) {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            element.clear();
            element.sendKeys(text);
        } catch (WebDriverException e) {
            throw new Error("SendKeys to element failed ...");
        }
    }

    protected WebElement findElement(By locator) {
        try {
            return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        } catch (WebDriverException e) {
            throw new Error("Finding element failed ...");
        }
    }

    protected List<WebElement> findElements(By locator) {
        try {
            return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
        } catch (WebDriverException e) {
            throw new Error("Finding elements failed ...");
        }
    }

    public int getRandomNumber() {
        Random rand = new Random();
        int r = rand.nextInt(1000000);
        return r;
    }

    public void takeScreenshot() {
        String screenshotDir = System.getProperty("user.dir") + File.separator + "screenshots";
        File directory = new File(screenshotDir);
        if (!directory.exists()) {
            directory.mkdir();
        }
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
        File scrFile = ((TakesScreenshot) context.driver).getScreenshotAs(OutputType.FILE);
        // System.out.println(System.getProperty("user.dir") + File.separator + "screenshots" + File.separator + "screenshot_" + timeStamp + ".png");
        try {
            FileUtils.copyFile(scrFile, new File(screenshotDir + File.separator + "screenshot_" + timeStamp + ".png"), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }


}
