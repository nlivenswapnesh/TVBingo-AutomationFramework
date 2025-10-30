package com.qa.pageLayer;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BusinessKYCVerification {

	private WebDriver driver;
	private WebDriverWait wait;

	public BusinessKYCVerification(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "(//input[@type=\"file\"])[1]")
	private WebElement uploadKYC;

	@FindBy(xpath = "//button[normalize-space()='Save and Next']")
	private WebElement saveAndNextBtn;
	@FindBy(xpath = "//button[@type=\"submit\"]")
	private WebElement save_btn;
@FindBy(xpath="//*[@data-testid=\"ArrowDropDownIcon\"]")
private WebElement applicationform;
	public void uploadBusinessLisense(String path) {
		uploadKYC.sendKeys(path);
	}

	public void uploadNationalInsuranceBoardRegistration(String path) {
		uploadKYC.sendKeys(path);
	}

	public void uploadOrganisationRegistrationDocument(String path) {
		uploadKYC.sendKeys(path);
	}

	public void ClickOnSaveandNext() {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", saveAndNextBtn);

		wait.until(ExpectedConditions.elementToBeClickable(saveAndNextBtn)).click();
	}

	public void ClickOnSave() {
		save_btn.click();
	}
	public void SelectApplicationForm(int index) throws InterruptedException
	{
		applicationform.click();
		Thread.sleep(500);

		for (int i = 0; i < index; i++) {
			applicationform.sendKeys(Keys.ARROW_DOWN);
			Thread.sleep(200); // Small wait between key presses
		}

		applicationform.sendKeys(Keys.ENTER);
		
	}
	

}
