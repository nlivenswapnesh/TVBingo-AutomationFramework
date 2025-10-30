package com.qa.utility;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.qa.testBase.BaseClass;

public class ExtentListenerClass implements ITestListener{


	ExtentSparkReporter htmlReporter;
	ExtentReports reports;
	ExtentTest test;

	public void configureReport(Class<?> testClass) {
		ReadConfig readConfig = new ReadConfig();
		String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		String reportName = testClass.getSimpleName() + timestamp + ".html";

		htmlReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "\\Reports\\" + reportName);
		reports = new ExtentReports();
		reports.attachReporter(htmlReporter);

		reports.setSystemInfo("Machine", "testpc1");
		reports.setSystemInfo("OS", "Windows 10");
		reports.setSystemInfo("Browser", readConfig.getBrowser());

		//htmlReporter.config().setDocumentTitle("TVBingo Automation Report");
		htmlReporter.config().setDocumentTitle(testClass.getSimpleName() + " Automation Report");
		htmlReporter.config().setReportName("Functional Test Results");
		htmlReporter.config().setTheme(Theme.DARK);
	}

	@Override
	public void onStart(ITestContext context) {
		
		
		System.out.println("Test Suite Started...");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("Test Suite Finished...");
		reports.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {
		Class<?> testClass = result.getTestClass().getRealClass();
		configureReport(testClass);
		System.out.println("Test Started: " + result.getName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Test Passed: " + result.getName());
		test = reports.createTest(result.getName());
		test.log(Status.PASS, MarkupHelper.createLabel("Test passed: " + result.getName(), ExtentColor.GREEN));
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("Test Failed: " + result.getName());
		test = reports.createTest(result.getName());
		test.log(Status.FAIL, MarkupHelper.createLabel("Test failed: " + result.getName(), ExtentColor.RED));

		Object testClass = result.getInstance();
		WebDriver driver = ((BaseClass) testClass).driver;

		String screenshotPath = BaseClass.captureScreenshot(driver, result.getName());

		File screenShotFile = new File(screenshotPath);
		if (screenShotFile.exists()) {
			try {
				test.fail("Screenshot on failure:");
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Test Skipped: " + result.getName());
		test = reports.createTest(result.getName());
		test.log(Status.SKIP, MarkupHelper.createLabel("Test skipped: " + result.getName(), ExtentColor.YELLOW));
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// Not used
	}
}
	

	
	
	

