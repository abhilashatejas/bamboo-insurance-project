package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class GetAQuotePage {

	private WebDriver driver;
	private WebDriverWait wait;

	public GetAQuotePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[text()='Get a Quote']")
	private WebElement getAQuoteButton;

	@FindBy(xpath = "//a[text()='Consumer']")
	private WebElement clickConsumerButton;

	@FindBy(xpath = "//*[@id=\"label_44_66_1\"]")
	private WebElement starthomeButton;

	@FindBy(xpath = "//*[@id=\"gform_next_button_44_1\"]")
	private WebElement continueButton;

	@FindBy(xpath = " //*[@id=\"label_44_66_2\"]")
	private WebElement clickAutoButton;

	@FindBy(xpath = "//*[@id=\"gform_next_button_44_24\"]")
	private WebElement finalcontinueButton;

	@FindBy(xpath = "/html/body/div[2]/div/div[3]/section/div/div/div[2]/div/div/div[2]/h2")
	private WebElement errormsg;

	@FindBy(name = "zip")
	private WebElement zipCodeInput;

	@FindBy(css = "button[type='submit']")
	private WebElement startQuoteButton;

	public void goToQuotePage() {
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		wait.until(ExpectedConditions.elementToBeClickable(getAQuoteButton)).click();
	}

	public void enterZipCode(String zip) {
		wait.until(ExpectedConditions.visibilityOf(zipCodeInput)).clear();
		zipCodeInput.sendKeys(zip);
	}

	public void clickStartQuote() {
		wait.until(ExpectedConditions.elementToBeClickable(startQuoteButton)).click();
	}

	public boolean isZipInputDisplayed() {
		return zipCodeInput.isDisplayed();
	}

	public void clickConsumerButton() {
		wait.until(ExpectedConditions.elementToBeClickable(clickConsumerButton)).click();
	}

	public void selectAutoOption() {
		wait.until(ExpectedConditions.elementToBeClickable(clickAutoButton)).click();
	}

	public void clickContinue() {
		wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
	}

	public void clickFinalContinue() {
		wait.until(ExpectedConditions.elementToBeClickable(finalcontinueButton)).click();
	}

	public String getFormErrorMessage() {
		wait.until(ExpectedConditions.visibilityOf(errormsg));
		return errormsg.getText();
	}

	public String getPageTitle() {
		return driver.getTitle();
	}

}
