package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.DriverSetup;

import java.time.Duration;
import java.util.List;

public class CitySearchPage {

    WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//input[@placeholder='Search for your city']")
    private WebElement citySearchInput;

    @FindBy(xpath = "//div[contains(text(),'No results found')]")
    private WebElement errorMessage;

    @FindBy(css = "ul > li:nth-child(1)")
    private List<WebElement> cityIcons;

    @FindBy(xpath = "//p[contains(text(),'View All Cities')]")
    private WebElement viewAllCitiesLink;

    public CitySearchPage() {
    	this.driver = DriverSetup.getDriver();
    	this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	PageFactory.initElements(driver, this);
    }

    public void searchCity(String cityName) {
        wait.until(ExpectedConditions.visibilityOf(citySearchInput)).clear();
        citySearchInput.sendKeys(cityName);
        citySearchInput.sendKeys(Keys.ENTER);
    }
    
    public void searchInvalidCity(String cityName) {
    	wait.until(ExpectedConditions.visibilityOf(citySearchInput)).clear();
        citySearchInput.sendKeys(cityName);
    }

    public boolean isCityDisplayed(String cityName) {
        try {
            WebElement cityResult = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("div[id=\"common-header-region\"] > span")));
            cityResult.getText().equalsIgnoreCase(cityName);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(errorMessage)).getText();
        } catch (Exception e) {
            return null;
        }
    }

    public void selectCityFromIcons(String cityName) {
        for (WebElement city : cityIcons) {
            if (city.getText().trim().equalsIgnoreCase(cityName)) {
                wait.until(ExpectedConditions.elementToBeClickable(city)).click();
                break;
            }
        }
    }

    public void clickViewAllCities() {
        wait.until(ExpectedConditions.elementToBeClickable(viewAllCitiesLink)).click();
    }

    // Get list of all available cities
    public boolean isCityList() {
    	
	    WebElement othercities = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Other Cities')]")));	    
	    WebElement hideAllCities = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(), 'Hide all cities')]")));
	    List<WebElement> cityList = wait.until(
	    	ExpectedConditions.refreshed(
	    		ExpectedConditions.visibilityOfAllElementsLocatedBy(
	    			By.xpath("//*[@id=\"bottomSheet-model-close\"]/div/div/div[2]/div[3]/ul/li")
	    		)
	        )
	    );
	    return othercities.isDisplayed() &&
	           hideAllCities.isDisplayed() &&
	           !cityList.isEmpty();
	}

}
