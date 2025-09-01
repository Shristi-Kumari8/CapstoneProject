package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.DriverSetup;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//div[text()='Sign in']")
    private WebElement signInButton;

    @FindBy(xpath = "//input[@type='tel']")
    private WebElement mobileNumberInput;

    @FindBy(xpath = "//div[text()='Continue']")
    private WebElement continueButton;

    @FindBy(xpath = "//div[contains(text(),'Invalid mobile number')]")
    private WebElement errorMessage;

    @FindBy(xpath = "//*[contains(text(),'Enter Verification Code') or contains(text(),'Verify')]")
    private WebElement otpPageHeader;


    public LoginPage() {
    	this.driver = DriverSetup.getDriver();
    	this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	PageFactory.initElements(driver, this);
    }


    // Close location popup if displayed
    public void closeLocationPopupIfPresent() {
        try {
            WebElement popupBtn = wait.withTimeout(Duration.ofSeconds(15))
                    .until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[contains(text(),'Detect my location')]")));
            if (popupBtn.isDisplayed()) {
                popupBtn.click();
                System.out.println("Location popup closed by clicking 'Detect my location'.");
            }
        } catch (Exception e) {
            System.out.println("No location popup displayed.");
        }
    }

    // Click Sign In button
    public void clickSignInButton() {
        wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();
    }

    // Enter mobile number
    public void enterMobileNumber(String mobileNumber) {
        wait.until(ExpectedConditions.visibilityOf(mobileNumberInput)).clear();
        mobileNumberInput.sendKeys(mobileNumber);
    }

    // Click continue
    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    // Get error message text
    public String getErrorMessage() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(errorMessage)).getText();
        } catch (Exception e) {
            return null;
        }
    }

    // Check if OTP page is displayed
    public boolean isOtpPageVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(otpPageHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Check if login page UI elements are visible
    public boolean areLoginFieldsVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(mobileNumberInput));
            wait.until(ExpectedConditions.elementToBeClickable(continueButton));
            return mobileNumberInput.isDisplayed() && continueButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
