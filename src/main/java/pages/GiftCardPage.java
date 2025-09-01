package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.DriverSetup;

import java.time.Duration;

public class GiftCardPage {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//a[contains(text(),'Gift Cards')]")
    WebElement giftCardSection;

    @FindBy(xpath = "//div[contains(text(),'Check Gift Card Balance')]")
    WebElement checkBalanceIcon;

    @FindBy(id = "gift-voucher")
    WebElement voucherInput;

    @FindBy(xpath = "//div[contains(text(),'Check Balance')]")
    WebElement checkBalanceButton;

    @FindBy(id = "error-gift-voucher")
    WebElement errorMessage;

    public GiftCardPage() {
    	this.driver = DriverSetup.getDriver();
    	this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	PageFactory.initElements(driver, this);
    }


    // Close Location Popup if present
    public void closeLocationPopupIfPresent() {
        try {
            WebElement popupBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//span[contains(text(),'Detect my location')]")));
            popupBtn.click();
            System.out.println("Location popup closed.");
        } catch (Exception e) {
            System.out.println("No location popup displayed.");
        }
    }

    public void navigateToGiftCardSection() {
        wait.until(ExpectedConditions.elementToBeClickable(giftCardSection)).click();
    }

    public boolean isCheckBalanceIconVisible() {
        return wait.until(ExpectedConditions.visibilityOf(checkBalanceIcon)).isDisplayed();
    }

    public void clickCheckBalanceIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(checkBalanceIcon)).click();
    }

    public void enterVoucherCode(String code) {
        wait.until(ExpectedConditions.visibilityOf(voucherInput)).clear();
        voucherInput.sendKeys(code);
        checkBalanceButton.click();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOf(errorMessage)).getText();
    }
}
