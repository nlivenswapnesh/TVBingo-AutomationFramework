package com.qa.pageLayer;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class KYCVerification {
	private WebDriver driver;
	private WebDriverWait wait;
	
	public KYCVerification(WebDriver driver)
	{
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "(//input[@type=\"file\"])[1]")
	private WebElement uploadKYC;
	@FindBy(xpath = "(//input[@type=\"file\"])[1]")
	private WebElement uploadPassport;
	@FindBy(xpath = "(//input[@type=\"file\"])[1]")
	private WebElement uploadNIB;

	@FindBy(xpath = "//button[normalize-space()='Save and Next']")
	private WebElement saveAndNextBtn;
	@FindBy(xpath = "//button[@type=\"submit\"]")
	private WebElement save_btn;
	public void uploadLicense(String path) {
		wait.until(ExpectedConditions.visibilityOf(uploadKYC));
		JavascriptExecutor js = (JavascriptExecutor) driver;

	    // Scroll the element into view
	    js.executeScript("arguments[0].scrollIntoView(true);", uploadKYC);
	    js.executeScript("arguments[0].value = '';", uploadKYC);

		uploadKYC.sendKeys(path);
	//	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(normalize-space(), \"Incorrect file uploaded. Please submit the correct document.\")]")));

	}
	public void uploadpassport(String path) {
		wait.until(ExpectedConditions.elementToBeClickable(uploadPassport));
		JavascriptExecutor js = (JavascriptExecutor) driver;

	    // Scroll the element into view
	    js.executeScript("arguments[0].scrollIntoView(true);", uploadPassport);
	    js.executeScript("arguments[0].value = '';", uploadPassport);

		
		uploadPassport.sendKeys(path);
	//	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(normalize-space(), \"Incorrect file uploaded. Please submit the correct document.\")]")));

	}
	public void uploadNIBID(String path) {
		wait.until(ExpectedConditions.elementToBeClickable(uploadNIB));
		JavascriptExecutor js = (JavascriptExecutor) driver;

	    // Scroll the element into view
	    js.executeScript("arguments[0].scrollIntoView(true);", uploadNIB);
	    js.executeScript("arguments[0].value = '';", uploadNIB);

		
		uploadNIB.sendKeys(path);
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(normalize-space(), \"Incorrect file uploaded. Please submit the correct document.\")]")));

	}
		
	public void ClickOnSaveandNext() {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", saveAndNextBtn);

		wait.until(ExpectedConditions.elementToBeClickable(saveAndNextBtn)).click();
	}
public void ClickOnSave()
{
	save_btn.click();
	}


public void uploadBusinessLisense(String path) {
	uploadKYC.sendKeys(path);
}

public void uploadNationalInsuranceBoardRegistration(String path) {
	uploadKYC.sendKeys(path);
}

public void uploadOrganisationRegistrationDocument(String path) {
	uploadKYC.sendKeys(path);
}


}
