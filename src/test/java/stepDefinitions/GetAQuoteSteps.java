
package stepDefinitions;

import base.Base;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.GetAQuotePage;
import pages.HomePage;

public class GetAQuoteSteps extends Base {

	@When("I click on the Get a Quote button")
	public void click_get_a_quote() {
		getAQuotePage = new GetAQuotePage(driver);
		getAQuotePage.goToQuotePage();
	}

	@Then("I should be on the Get a Quote page containing the URL {string}")
	public void verify_quote_page(String expectedURL) {
		String currentUrl = driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains(expectedURL), "URL does not match. Current URL is: " + currentUrl);

	}

	@Then("the next step should be loaded")
	public void verify_next_step_loaded() {
		// Here we check if the next form or element is loaded — this may vary
		// For now, check URL or some indicative element on next screen
		Assert.assertFalse(driver.getCurrentUrl().endsWith("/quote"), "Still on the quote page");
	}

	@And("I click on consumer")
	public void i_click_on_consumer() {
		getAQuotePage.clickConsumerButton();
	}

	@And("I click on Auto and continue")
	public void i_click_on_auto_and_continue() {
		getAQuotePage.selectAutoOption();
		getAQuotePage.clickContinue();
	}

	@And("click on continue without the inputs")
	public void click_continue_without_inputs() {
		getAQuotePage.clickFinalContinue();
	}

	@Then("I should see an error message {string}")
	public void i_should_see_error_message(String expectedMsg) {
		String actualMsg = getAQuotePage.getFormErrorMessage();
		Assert.assertTrue(actualMsg.contains(expectedMsg), "Expected: " + expectedMsg + " but found: " + actualMsg);
	}
}
