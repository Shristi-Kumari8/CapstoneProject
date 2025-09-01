package utils;

import base.DriverSetup;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class ScreenshotUtils {

    public static String takeScreenshot(String testName) {
        WebDriver driver = DriverSetup.getDriver();
        if (driver == null) {
            throw new RuntimeException("WebDriver is not initialized. Cannot take screenshot.");
        }

        String screenshotPath = "screenshots/" + testName + ".png";

        try {
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File(screenshotPath);
            FileUtils.copyFile(srcFile, destFile);
            System.out.println("Screenshot saved at: " + screenshotPath);
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Failed to save screenshot for: " + testName);
        }

        return screenshotPath;
    }
}
