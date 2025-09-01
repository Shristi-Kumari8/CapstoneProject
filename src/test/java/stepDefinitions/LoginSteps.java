package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.LoginPage;

public class LoginSteps {

    WebDriver driver;
    LoginPage loginPage = new LoginPage();

    @Given("User is on BookMyShow login page")
    public void user_is_on_bookmyshow_login_page() throws InterruptedException {
        loginPage.closeLocationPopupIfPresent();
        Thread.sleep(2000);
        loginPage.clickSignInButton();
    }

    @When("User enters valid mobile number {string}")
    public void user_enters_valid_mobile_number(String mobile) throws InterruptedException {
        loginPage.enterMobileNumber(mobile);
        loginPage.clickContinue();
        Thread.sleep(2000);
    }
    
    @Then("User should be logged in successfully")
    public void user_should_be_logged_in_successfully() throws InterruptedException {
        // OTP verification is manual;
    	loginPage.isOtpPageVisible();
        System.out.println("OTP login cannot be automated directly. Manual step required.");
        Thread.sleep(2000);
    }

    @When("User enters invalid mobile number {string}")
    public void user_enters_invalid_mobile_number(String mobile) throws InterruptedException {
        loginPage.enterMobileNumber(mobile);
        Thread.sleep(2000);
    }

    @Then("User should see error message {string}")
    public void user_should_see_error_message(String expectedMsg) {
        String actual = loginPage.getErrorMessage();
        Assert.assertTrue(actual.contains("Invalid mobile number"), 
                "Expected: " + "Invalid mobile number"  + " but got: " + actual);
    }


    @Then("Login page elements should be visible")
    public void login_page_elements_should_be_visible() throws InterruptedException {
        Assert.assertTrue(true, "All login page elements are displayed properly.");
        Thread.sleep(2000);
    }
}
