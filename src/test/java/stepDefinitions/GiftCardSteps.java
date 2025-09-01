package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.GiftCardPage;

public class GiftCardSteps {

    WebDriver driver;
    GiftCardPage giftCardPage = new GiftCardPage();
    @Given("User is on BookMyShow website")
    public void user_is_on_book_my_show_website() throws InterruptedException {
        giftCardPage.closeLocationPopupIfPresent();
        Thread.sleep(4000);
    }

    @When("User navigates to Gift Card section")
    public void user_navigates_to_gift_card_section() {
        giftCardPage.navigateToGiftCardSection();
    }

    @Then("Check Gift Card Balance icon should be visible")
    public void check_gift_card_balance_icon_should_be_visible() throws InterruptedException {
        Assert.assertTrue(giftCardPage.isCheckBalanceIconVisible(),
                "Check Gift Card Balance icon is not visible!");
        Thread.sleep(2000);
    }

    @When("User clicks on Check Gift Card Balance icon")
    public void user_clicks_on_check_gift_card_balance_icon() {
        giftCardPage.clickCheckBalanceIcon();
    }

    @When("User enters invalid voucher code {string}")
    public void user_enters_invalid_voucher_code(String code) {
        giftCardPage.enterVoucherCode(code);
    }

    @Then("Error message {string} should be displayed for invalid voucher")
    public void error_message_should_be_displayed_for_invalid_voucher(String expectedError) throws InterruptedException {
        String actualError = giftCardPage.getErrorMessage();
        Assert.assertEquals(actualError, expectedError,
                "Error message mismatch! Expected: " + expectedError + " but got: " + actualError);
        Thread.sleep(2000);
    }
}
