package stepDefinitions;

import base.Base;
import pages.HomePage;
import io.cucumber.java.en.*;
import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomeSteps extends Base {

	@Given("I navigate to the Bamboo Insurance homepage")
	public void navigate_to_homepage() {
		homePage = new HomePage(driver);
		driver.get("https://bambooinsurance.com/");
		System.out.println("--------------------------Navigated to HomePage---------------------------");
		homePage.acceptCookies();
	}

	@Then("the page title should contain {string}")
	public void verify_title_contains(String expected) {
		String title = homePage.getPageTitle();
		System.out.println("Page Title: " + title);
		Assert.assertTrue(title.contains(expected), "Title does not contain expected text. Found: " + title);
	}
}
