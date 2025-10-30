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

import com.qa.utility.ElementUtils;

public class MyProfileHost {
	
	private WebDriver driver;
	private WebDriverWait wait;
	private ElementUtils utils;

	public MyProfileHost(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		this.utils = new ElementUtils(driver); 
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
	@FindBy(xpath = "//input[@name=\"userDetails.username\"]")
	private WebElement username;
	@FindBy(xpath = "(//input[@aria-autocomplete=\"list\"])[2]")
	private WebElement UserRole;
	@FindBy(xpath = "(//input[@type=\"file\"])[1]")
	private WebElement Upload;
	@FindBy(xpath = "//input[@name=\"professionalExperience.experienceLevel\"]")
	private WebElement ExperienceLevel;
	@FindBy(xpath = "//input[@name=\"professionalExperience.experienceYears\"]")
	private WebElement ExperienceYears;
	@FindBy(xpath = "//input[@aria-autocomplete=\"list\"]")
	private WebElement Availability;
	@FindBy(xpath = "//textarea[@name='professionalExperience.description']")
	private WebElement Notes;
	@FindBy(xpath = "//input[@name=\"bankDetails.bankName\"]")
	private WebElement bankName;
	@FindBy(xpath = "//input[@name=\"bankDetails.branchName\"]")
	private WebElement branchName;
	@FindBy(xpath = "//input[@name=\"bankDetails.bankNumber\"]")
	private WebElement branchNumber;
	@FindBy(xpath = "//input[@name=\"bankDetails.accountNumber\"]")
	private WebElement Acc_Number;
	@FindBy(xpath = "//input[@name=\"bankDetails.transitDetails\"]")
	private WebElement TransitNumber;
	@FindBy(xpath = "(//input[@class=\"MuiInputBase-input MuiOutlinedInput-input MuiInputBase-inputAdornedEnd css-1gcaj83\"])[3]")
	private WebElement uploadKYC;
	@FindBy(xpath = "//input[@id=\"«r10a»\"]")
	private WebElement uploadPassport;
	@FindBy(xpath = "//input[@id=\"«rb9»\"]")
	private WebElement uploadNIB;
	@FindBy(xpath = "//button[normalize-space()='Save and Next']")
	private WebElement saveAndNextBtn;
	@FindBy(xpath = "//button[@type=\"submit\"]")
	private WebElement save_btn;

	@FindBy(xpath = "//span[contains(text(), 'Admin staff updated successfully.')]")
	private WebElement Successful_edit;
@FindBy(xpath="//div[@class='MuiGrid-root MuiGrid-item MuiGrid-grid-xs-12 MuiGrid-grid-sm-6 MuiGrid-grid-md-4 css-1twzmnh']//a[@class='MuiTypography-root MuiTypography-inherit MuiLink-root MuiLink-underlineAlways link_color required-asterisk ml-1 css-mfxuab']")
private WebElement remove;
@FindBy(xpath="//button[contains(text(),'Delete')]")
private WebElement confirm_delete;
	public void editFirstName(String FirstName) {

		wait.until(ExpectedConditions.elementToBeClickable(First_Name));

		utils.clearAndType(First_Name, FirstName);
	}

	public void editMiddleName(String MiddleName) {
		utils.clearAndType(Middle_Name, MiddleName);

	}

	public void editLastName(String LastName) {
		utils.clearAndType(Last_Name, LastName);

	}

	public void editEmailAddress(String Email) {
		utils.clearAndType(Email_Address, Email);

	}

	public void editMobileNumber(String Mobile) {
		wait.until(ExpectedConditions.visibilityOf(Mobile_Number));
		utils.clearAndType(Mobile_Number, Mobile);
	}

	public void editIsland(int index) throws InterruptedException {
		// click to focus / open dropdown
		islanddropdown.click();
		Thread.sleep(500);

		for (int i = 0; i < index; i++) {
			islanddropdown.sendKeys(Keys.ARROW_DOWN);
			Thread.sleep(200); // Small wait between key presses
		}

		islanddropdown.sendKeys(Keys.ENTER);

	}

	public void editusername(String usrname) {
		username.clear();
		username.sendKeys(usrname);
	}

	public void editRole(int index) throws InterruptedException {
		UserRole.click();
		Thread.sleep(500);

		for (int i = 0; i < index; i++) {
			UserRole.sendKeys(Keys.ARROW_DOWN);
			Thread.sleep(200); // Small wait between key presses
		}

		UserRole.sendKeys(Keys.ENTER);
	}

	public void edituploadImage(String path) {
		Upload.sendKeys(path);

	}

	public void editExperienceLevel(int index) throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 0);");

		js.executeScript("arguments[0].scrollIntoView(true);", ExperienceLevel);
		ExperienceLevel.click();
		Thread.sleep(500);

		for (int i = 0; i < index; i++) {
			ExperienceLevel.sendKeys(Keys.ARROW_DOWN);
			Thread.sleep(200); // Small wait between key presses
		}

	}

	public void editExperienceYear(String years) throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(ExperienceYears));
		
		utils.clearAndType(ExperienceYears, years);

		
		}
	

	public void editAvailability(int index) throws InterruptedException {
		Availability.click();
		Thread.sleep(500);

		for (int i = 0; i < index; i++) {
			Availability.sendKeys(Keys.ARROW_DOWN);
			Thread.sleep(200); // Small wait between key presses
		}

		Availability.sendKeys(Keys.ENTER);
	}

	public void editnotes(String note) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", Notes);
		wait.until(ExpectedConditions.visibilityOf(Notes));
		
		utils.clearAndType(Notes, note);
			
		}
	

	public void editBankName(String bankname) {

		utils.clearAndType(bankName, bankname);
	
	}

	public void editBranchName(String branchname) {

		utils.clearAndType(branchName, branchname);
	
	}

	public void editBranchNumber(String branchnumber) {

		utils.clearAndType(branchNumber, branchnumber);
		
	}

	public void editAccountNumber(String accnumber) {

		utils.clearAndType(Acc_Number, accnumber);
	
	}

	public void editTransitNumber(String transitnumber)

	{
		utils.clearAndType(TransitNumber, transitnumber);
	
	}

	public void edituploadLicense(String path) {
		wait.until(ExpectedConditions.visibilityOf(uploadKYC));
		JavascriptExecutor js = (JavascriptExecutor) driver;

	    // Scroll the element into view
	    js.executeScript("arguments[0].scrollIntoView(true);", uploadKYC);
	    js.executeScript("arguments[0].value = '';", uploadKYC);

		uploadKYC.sendKeys(path);
	}

	public void edituploadpassport(String path) {
		uploadKYC.sendKeys(path);
	}

	public void edituploadNIBID(String path) {
		uploadKYC.sendKeys(path);
	}

	public void ClickOnSaveandNext() {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", saveAndNextBtn);

		wait.until(ExpectedConditions.elementToBeClickable(saveAndNextBtn)).click();
	}

	public void ClickOnSave() {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});",
				save_btn);
		wait.until(ExpectedConditions.elementToBeClickable(save_btn));
		try {
			save_btn.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", save_btn);
		}
	}

	public String getSuccessMessageText() {
		wait.until(ExpectedConditions.visibilityOf(Successful_edit));
		return Successful_edit.getText().trim();
	}
public void removeUploadDocument()
{wait.until(ExpectedConditions.visibilityOf(remove));
JavascriptExecutor js = (JavascriptExecutor) driver;

// Scroll the element into view
js.executeScript("arguments[0].scrollIntoView(true);", remove);
js.executeScript("arguments[0].value = '';", remove);
	}

public void confirmDeleteDocument()

{wait.until(ExpectedConditions.elementToBeClickable(confirm_delete));
	confirm_delete.click();
	}
}



