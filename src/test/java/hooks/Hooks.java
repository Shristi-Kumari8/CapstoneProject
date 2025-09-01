package hooks;

import base.ConfigLoader;
import base.DriverSetup;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.ScreenshotUtils;

import org.openqa.selenium.WebDriver;

public class Hooks {
    private WebDriver driver;

    @Before
    public void setUp() {
        // Fetch directly from DriverSetup
        driver = DriverSetup.getDriver();
        driver.get(ConfigLoader.getProperty("url"));
    }

    @After
    public void tearDown(Scenario scenario) {
			if (scenario.isFailed()) {
			    System.out.println("Scenario failed: " + scenario.getName());
			    String screenshotPath = ScreenshotUtils.takeScreenshot(scenario.getName());
			    try {
			        scenario.attach(
			            java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(screenshotPath)),
			            "image/png",
			            scenario.getName()
			        );
			    } catch (Exception e) {
			        e.printStackTrace();
			    }
		}
        System.out.println("  Test Finished ");
        DriverSetup.quitDriver();
    }
}
