package uiTests.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.maven.surefire.shared.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import uiTests.pages.BasePage;
import uiTests.pages.PageManager;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Properties;

public class Hooks {

    private final TestContext context;

    private BasePage bp;

    public Hooks(TestContext context) {
        this.context = context;
    }

    @Before
    public void before() {
        this.loadConfigFile();
        ChromeOptions options = new ChromeOptions();

        if (IsRunningInGithub() || context.configProperties.getProperty("isHeadless").equals("true")) {
            options.addArguments("--disable-dev-shm-usage");  // Overcomes limited resource problems
            options.addArguments("--no-sandbox");  // Required in Docker containers
            options.addArguments("--headless=new");
            context.driver = new ChromeDriver(options);
        } else {
            context.driver = new ChromeDriver();
        }
        context.pm = new PageManager(context);
        ;
        openOnSecondScreen_ForLecturerDemoOnly();

    }

    private boolean IsRunningInGithub() {
        boolean inGithub = false;
        File file = new File(System.getProperty("user.dir") + File.separator + "runInGithub.txt");
        if (file.exists()) {
            context.configProperties.setProperty("isHeadless", "true");
            inGithub = true;
        }
        return inGithub;
    }

    @After
    public void after(Scenario scenario) {
        bp = new BasePage(context);
        if (scenario.isFailed()) {
            bp.takeScreenshot();
        }
        waitBeforeClosing_ForLecturerDemoOnly();
        context.driver.quit();
    }

// ******************  Helper methods  *****************

    private void loadConfigFile() {
        Properties configProperties = new Properties();
        try {
            // Try loading from classpath first (works in all environments)
            InputStream input = getClass().getClassLoader().getResourceAsStream("uiTests/configs/courseConfig.properties");
            if (input == null) {
                // Fallback to file system path
                input = new FileInputStream("src/test/java/uiTests/configs/courseConfig.properties");
            }
            configProperties.load(input);
            input.close();
        } catch (IOException ex) {
            throw new Error("Config file not loaded: " + ex.getMessage());
        }
        context.configProperties = configProperties;
    }


    private void openOnSecondScreen_ForLecturerDemoOnly() {
        if (context.configProperties.getProperty("showOnSecondScreen").equals("true") || IsOnLecturerPc()) {
            Point point = new Point(-1900, 0);
            context.driver.manage().window().setPosition(point);
        }
    }

    private void waitBeforeClosing_ForLecturerDemoOnly() {
        if (IsOnLecturerPc()) {
            try {
                Thread.sleep(5000);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private boolean IsOnLecturerPc() {
        boolean inLecturerPc = false;
        File file = new File(System.getProperty("user.dir") + File.separator + "runInLecturerPc.txt");
        if (file.exists()) {
            inLecturerPc = true;
        }
        return inLecturerPc;
    }

}
