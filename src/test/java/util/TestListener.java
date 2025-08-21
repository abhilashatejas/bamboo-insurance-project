package util;

import base.Base;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;

public class TestListener implements ITestListener {

	@Override
	public void onTestFailure(ITestResult result) {
		// Capture screenshot on failure
		WebDriver driver = Base.getDriver();
		if (driver != null) {
			File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			try {
				FileUtils.copyFile(screenshot, new File("target/screenshots/" + result.getName() + "_failure.png"));
				System.out.println("Screenshot taken for failed test: " + result.getName());
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
}
