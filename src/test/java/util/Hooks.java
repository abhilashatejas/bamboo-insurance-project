package util;

import org.openqa.selenium.OutputType;

import com.aventstack.extentreports.*;
import util.ExtentManager;
import base.Base;
import io.cucumber.java.*;
import pages.HomePage;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;

public class Hooks extends Base {

	private static ExtentReports extent;
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	@BeforeAll
	public static void setupExtent() {
		extent = ExtentManager.getInstance();
	}

	@Before
	public void beforeScenario(Scenario scenario) {
		initializeDriver(); // from Base class
		ExtentTest extentTest = extent.createTest(scenario.getName());
		test.set(extentTest);
	}

	@After
	public void tearDown(io.cucumber.java.Scenario scenario) {
		// Capture screenshot if the scenario fails
		if (scenario.isFailed()) {
			File screenshot = ((TakesScreenshot) Base.getDriver()).getScreenshotAs(OutputType.FILE);
			try {
				FileUtils.copyFile(screenshot, new File("target/screenshots/" + scenario.getName() + "_failure.png"));
				System.out.println("Screenshot taken for failed scenario: " + scenario.getName());
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		Base.quitDriver();
	}

	@AfterAll
	public static void tearDownExtent() {
		extent.flush();
	}

}
