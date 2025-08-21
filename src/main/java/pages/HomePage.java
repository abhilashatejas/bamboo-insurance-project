package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage {

	private WebDriver driver;
	private WebDriverWait wait;

	@FindBy(css = "a[href*='Coverage']")
	private WebElement coverageMenu;

	@FindBy(css = "a[href*='Homeowners']")
	private WebElement homeownersLink;

	@FindBy(css = "a[href*='Renters']")
	private WebElement rentersLink;

	@FindBy(css = "a[href*='Auto']")
	private WebElement autoLink;

	@FindBy(css = "a[href*='Make a Payment']")
	private WebElement makePayment;

	@FindBy(css = "a[href*='Policyholder Portal']")
	private WebElement policyholderPortal;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // 10s timeout
		PageFactory.initElements(driver, this);
	}

	public String getPageTitle() {
		return driver.getTitle();
	}

	public void clickCoverageMenu() {
		wait.until(ExpectedConditions.elementToBeClickable(coverageMenu));
		coverageMenu.click();
	}

	public void clickHomeowners() {
		wait.until(ExpectedConditions.elementToBeClickable(homeownersLink));
		homeownersLink.click();
	}

	public void clickRenters() {
		rentersLink.click();
	}

	public void clickAuto() {
		autoLink.click();
	}

	public void clickMakePayment() {
		makePayment.click();
	}

	public void clickPolicyholderPortal() {
		policyholderPortal.click();
	}

	public void acceptCookies() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		System.out.println("------------------------Encountered cookie---------------------------");
		WebElement acceptButton = wait
				.until(ExpectedConditions.elementToBeClickable(By.id("hs-eu-confirmation-button")));
		acceptButton.click();
	}

}
