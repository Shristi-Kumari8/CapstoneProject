package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.MovieSearchPage;

public class MovieSearchSteps {

    WebDriver driver;
    MovieSearchPage movieSearchPage = new MovieSearchPage();

    @Given("User is on BookMyShow home page")
    public void user_is_on_bookmyshow_home_page() throws InterruptedException {
        movieSearchPage.closeLocationPopupIfPresent();
        Thread.sleep(2000);
    }

    @When("user searches for one of the currently running movies")
    public void user_searches_for_one_of_the_currently_running_movies() throws InterruptedException {
        movieSearchPage.searchMovie();
    }

    @Then("results for the same movie are shown")
    public void results_for_the_same_movie_are_shown() throws InterruptedException {
        Assert.assertTrue(movieSearchPage.isMovieDisplayed(),
                "Movie not found in search results: ");
        Thread.sleep(2000);
    }

    @Then("Movie Search page UI elements should be visible")
    public void movie_search_page_ui_elements_should_be_visible() {
        Assert.assertTrue(movieSearchPage.areUIElementsVisible(),
                "Movie Search UI elements are not visible!");
    }

    @When("User clicks on Movies tab")
    public void user_clicks_on_movies_tab() {
        movieSearchPage.clickMoviesTab();
    }

    @When("User clicks on Explore Upcoming Movies link")
    public void user_clicks_on_explore_upcoming_movies_link() throws InterruptedException {
        movieSearchPage.clickExploreUpcomingMovies();
        Thread.sleep(2000);
    }

    @Then("{string} link should be visible")
    public void link_should_be_visible(String expectedText) throws InterruptedException {
        Assert.assertTrue(movieSearchPage.isInCinemasNearYouVisible(),
                expectedText + " link is not visible!");
        Thread.sleep(2000);
    }
}
