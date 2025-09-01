package stepDefinitions;

import io.cucumber.java.en.*;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.CitySearchPage;

public class CitySearchSteps {
	
	WebDriver driver;
    CitySearchPage citySearchPage = new CitySearchPage();
    
    @Given("User is on BookMyShow city page")
    public void user_is_on_book_my_show_city_page() {
    }
    @When("User searches for city {string}")
    public void user_searches_for_city(String cityName) {
        citySearchPage.searchCity(cityName);
    }

    @Then("The search results should display city {string}")
    public void the_search_results_should_display_city(String cityName) throws InterruptedException {
        Assert.assertTrue(citySearchPage.isCityDisplayed(cityName),
                "City " + cityName + " not found in search results!");
        Thread.sleep(2000);
    }

    @When("User searches for invalid city {string}")
    public void user_searches_for_invalid_city(String cityName) {
        citySearchPage.searchInvalidCity(cityName);
    }

    @Then("User should see error message for invalid city search {string}")
    public void user_should_see_error_message_for_invalid_city_search(String expectedError) throws InterruptedException {
    	String actual = citySearchPage.getErrorMessage();
        Assert.assertTrue(actual.contains("No results found"), 
                "Expected: " + "No results found"  + " but got: " + actual);
        Thread.sleep(2000);
    }

    @When("User selects city {string} from city icons")
    public void user_selects_city_from_city_icons(String cityName) {
        citySearchPage.selectCityFromIcons(cityName);
    }

    @Then("The selected city should be {string}")
    public void the_selected_city_should_be(String cityName) throws InterruptedException {
    	citySearchPage.isCityDisplayed(cityName);
    	Thread.sleep(2000);
    }

    @When("User clicks on city dropdown and selects {string}")
    public void user_clicks_on_city_dropdown_and_selects(String string) {
        citySearchPage.clickViewAllCities();
    }

    @Then("non popular cities should be available in the list")
	public void non_popular_cities_should_be_available_in_the_list() {
	    Assert.assertTrue(citySearchPage.isCityList(), "Other Cities list not displayed");
	}

}
