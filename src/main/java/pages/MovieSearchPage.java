package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.DriverSetup;

import java.time.Duration;

public class MovieSearchPage {

    WebDriver driver;
    WebDriverWait wait;
    
    public String movieName;

    @FindBy(xpath = "//a[contains(text(),'Movies')]")
    WebElement moviesTab;

    @FindBy(xpath = "//span[contains(text(),'Search for Movies, Events, Plays, Sports and Activities')]")
    WebElement searchBox;
    
    @FindBy(xpath = "//input[@placeholder='Search for Movies, Events, Plays & more']") 
    WebElement searchbar;

    @FindBy(xpath = "//img[contains(@alt,'Param Sundari')]")
    WebElement currunningmovie;
	@FindBy(css="h1")
	WebElement movieHead;


    @FindBy(xpath = "//img[@alt='Coming Soon']")
    WebElement exploreUpcomingMoviesLink;

    @FindBy(xpath = "//img[@alt='Now Showing']")
    WebElement inCinemasNearYou;

    public MovieSearchPage() {
    	this.driver = DriverSetup.getDriver();
    	this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	PageFactory.initElements(driver, this);
    }


    // Close Detect My Location Popup if present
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

    // Search for movie
    public void searchMovie() throws InterruptedException {
    	movieName =wait.until(ExpectedConditions.visibilityOf(currunningmovie)).getAttribute("alt");
		currunningmovie.click();
		Thread.sleep(2000);

    }

    // Validate movie result
    public boolean isMovieDisplayed() {
       
    	String searchresult=wait.until(ExpectedConditions.visibilityOf(movieHead)).getText();
    	return movieName.equalsIgnoreCase(searchresult); 
    }

    // Click Movies tab
    public void clickMoviesTab() {
        wait.until(ExpectedConditions.elementToBeClickable(moviesTab)).click();
    }

    // Click Explore Upcoming Movies
    public void clickExploreUpcomingMovies() {
        wait.until(ExpectedConditions.elementToBeClickable(exploreUpcomingMoviesLink)).click();
    }

    // Validate "In Cinemas Near You"
    public boolean isInCinemasNearYouVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(inCinemasNearYou)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // UI elements validation
    public boolean areUIElementsVisible() {
        return (moviesTab.isDisplayed() && searchBox.isDisplayed());
    }
}
