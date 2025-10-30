package com.qa.pageLayer;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddAdminStaffPage {

	private WebDriver driver;
	private WebDriverWait wait;

	public AddAdminStaffPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//input[@name=\"userDetails.firstName\"]")
	private WebElement First_Name;

	@FindBy(xpath = "//input[@name=\"userDetails.middleName\"]")
	private WebElement Middle_Name;

	@FindBy(xpath = "//input[@name=\"userDetails.lastName\"]")
	private WebElement Last_Name;
	@FindBy(xpath = "//input[@name=\"userDetails.email\"]")
	private WebElement Email_Address;
	@FindBy(xpath = "//input[@name=\"userDetails.mobileNumber\"]")
	private WebElement Mobile_Number;

	@FindBy(xpath = "//input[@name=\"userDetails.state\"]")
	private WebElement islanddropdown;

	@FindBy(xpath = "//input[@name=\"userDetails.password\"]")
	private WebElement Password_field;
	@FindBy(xpath = "(//input[@aria-autocomplete=\"list\"])[2]")
	private WebElement UserRole;
	
	@FindBy(xpath = "(//input[@type=\"file\"])[1]")
	private WebElement Uploadpic;
	@FindBy(xpath = "(//input[@type=\"file\"])[3]")
	private WebElement uploadKYC;
	@FindBy(xpath = "(//input[@type=\"file\"])[3]")
	private WebElement uploadPassport;
	@FindBy(xpath = "(//input[@type=\"file\"])[3]")
	private WebElement uploadNIB;
	@FindBy(xpath = "//button[normalize-space()='Save and Next']")
	private WebElement saveAndNextBtn;
	@FindBy(xpath = "//button[@type=\"submit\"]")
	private WebElement save_btn;
	@FindBy(xpath = "//span[contains(text(), 'Admin staff has been created successfully.')]")
	private WebElement Success_Msg;

//Identification Details
	public void enterFirstName(String FirstName) {
		First_Name.sendKeys(FirstName);
	}

	public void enterMiddleName(String MiddleName) {
		Middle_Name.sendKeys(MiddleName);

	}

	public void enterLastName(String LastName) {
		Last_Name.sendKeys(LastName);
	}

	public void enterEmailAddress(String Email) {
		Email_Address.sendKeys(Email);
	}

	public void enterMobileNumber(String Mobile) {
		wait.until(ExpectedConditions.visibilityOf(Mobile_Number)).clear();
		Mobile_Number.sendKeys(Mobile);
	}

	public void selectIsland(int index) throws InterruptedException {
		// click to focus / open dropdown
		islanddropdown.click();
		Thread.sleep(500);

		for (int i = 0; i < index; i++) {
			islanddropdown.sendKeys(Keys.ARROW_DOWN);
			Thread.sleep(200); // Small wait between key presses
		}

		islanddropdown.sendKeys(Keys.ENTER);
	}

	public void enterPassword(String pwd) {
		Password_field.sendKeys(pwd);
	}
	
		public void selectRole(int index) throws InterruptedException {
			UserRole.click();
			Thread.sleep(500);

			for (int i = 0; i < index; i++) {
				UserRole.sendKeys(Keys.ARROW_DOWN);
				Thread.sleep(200); // Small wait between key presses
			}

			UserRole.sendKeys(Keys.ENTER);
		}
		
	
	public void uploadImage(String path) {
		Uploadpic.sendKeys(path);

	}
	
	public void uploadLicense(String path) {
	   // By locator = By.xpath("(//input[@type='file'])[2]");

	    WebElement fileInput = new WebDriverWait(driver, Duration.ofSeconds(60))
	            .until(ExpectedConditions.refreshed(
	                    ExpectedConditions.elementToBeClickable(uploadKYC)
	            ));

	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", fileInput);
	    fileInput.sendKeys(path);
	}


	/*
	 * public void uploadLicense(String path) {
	 * 
	 * wait.until(ExpectedConditions.visibilityOf(uploadKYC)); JavascriptExecutor js
	 * = (JavascriptExecutor) driver;
	 * 
	 * // Scroll the element into view
	 * js.executeScript("arguments[0].scrollIntoView(true);", uploadKYC);
	 * js.executeScript("arguments[0].value = '';", uploadKYC);
	 * 
	 * uploadKYC.sendKeys(path); //
	 * wait.until(ExpectedConditions.visibilityOfElementLocated(By.
	 * xpath("//span[contains(normalize-space(), \"Incorrect file uploaded. Please submit the correct document.\")]"
	 * )));
	 * 
	 * uploadKYC.sendKeys(path); }
	 */
	
	public void uploadpassport(String path) {
		   // By locator = By.xpath("(//input[@type='file'])[2]");

		    WebElement fileInput = new WebDriverWait(driver, Duration.ofSeconds(60))
		            .until(ExpectedConditions.refreshed(
		                    ExpectedConditions.elementToBeClickable(uploadPassport)
		            ));

		    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", fileInput);
		    fileInput.sendKeys(path);
		}

	/*
	 * public void uploadpassport(String path) {
	 * wait.until(ExpectedConditions.elementToBeClickable(uploadPassport));
	 * JavascriptExecutor js = (JavascriptExecutor) driver;
	 * 
	 * // Scroll the element into view
	 * js.executeScript("arguments[0].scrollIntoView(true);", uploadPassport);
	 * js.executeScript("arguments[0].value = '';", uploadPassport);
	 * 
	 * 
	 * uploadPassport.sendKeys(path);
	 * //wait.until(ExpectedConditions.visibilityOfElementLocated(By.
	 * xpath("//span[contains(normalize-space(), \"Incorrect file uploaded. Please submit the correct document.\")]"
	 * )));
	 * 
	 * }
	 */
	
	public void uploadNIBID(String path) {
		   // By locator = By.xpath("(//input[@type='file'])[2]");

		    WebElement fileInput = new WebDriverWait(driver, Duration.ofSeconds(60))
		            .until(ExpectedConditions.refreshed(
		                    ExpectedConditions.elementToBeClickable(uploadNIB)
		            ));

		    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", fileInput);
		    fileInput.sendKeys(path);
		}

	/*
	 * public void uploadNIBID(String path) {
	 * wait.until(ExpectedConditions.elementToBeClickable(uploadPassport));
	 * JavascriptExecutor js = (JavascriptExecutor) driver;
	 * 
	 * // Scroll the element into view
	 * js.executeScript("arguments[0].scrollIntoView(true);", uploadPassport);
	 * js.executeScript("arguments[0].value = '';", uploadPassport);
	 * 
	 * 
	 * uploadPassport.sendKeys(path); //
	 * wait.until(ExpectedConditions.visibilityOfElementLocated(By.
	 * xpath("//span[contains(normalize-space(), \"Incorrect file uploaded. Please submit the correct document.\")]"
	 * )));
	 * 
	 * }
	 */

	public void ClickOnSaveandNext() {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", saveAndNextBtn);

		wait.until(ExpectedConditions.elementToBeClickable(saveAndNextBtn)).click();
	}

	public void ClickOnSave() {
		wait.until(ExpectedConditions.elementToBeClickable(save_btn));
		 ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", save_btn);

save_btn.click();
		
		
	}
		public String getSuccessMessageText() {
	        wait.until(ExpectedConditions.visibilityOf(Success_Msg));
	        return Success_Msg.getText().trim();
	}
}

