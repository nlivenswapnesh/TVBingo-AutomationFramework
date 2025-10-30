package com.qa.pageLayer;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddPlayer {

	private WebDriver driver;
	private WebDriverWait wait;
	public AddPlayer(WebDriver driver)
	{
		
		this.driver= driver;
		this.wait= new WebDriverWait(driver,Duration.ofSeconds(50));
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
//@FindBy(xpath="//div[@class=\"MuiGrid-root MuiGrid-item MuiGrid-grid-xs-12 css-15j76c0\"]")
//private WebElement dob;
	
@FindBy(xpath="(//div[@class=\"MuiInputAdornment-root MuiInputAdornment-positionEnd MuiInputAdornment-outlined MuiInputAdornment-sizeMedium css-xhyo8a\"])[2]")
private WebElement Cal;

@FindBy(xpath="//button[@aria-label=\"calendar view is open, switch to year view\"]")
private WebElement Caldropdown;

@FindBy(xpath="//div[@class=\"MuiPickersCalendarHeader-label css-8633fn\"]")
private WebElement MonthandYear;

@FindBy(xpath="(//button[@class=\"MuiButtonBase-root MuiPickersDay-root MuiPickersDay-dayWithMargin css-mmeqe4\"])[1]")
private WebElement date;

	@FindBy(xpath = "(//input[@type=\"file\"])[1]")
	private WebElement Uploadpic;
	
	
	
	@FindBy(xpath = "//input[@name=\"bankDetails.bankName\"]")
	private WebElement bankName;
	
	@FindBy(xpath = "//input[@name=\"bankDetails.branchName\"]")
	private WebElement branchName;
	
	@FindBy(xpath = "//input[@name=\"bankDetails.bankNumber\"]")
	private WebElement bankNumber;
	
	@FindBy(xpath = "//input[@name=\"bankDetails.accountNumber\"]")
	private WebElement Acc_Number;
	
	@FindBy(xpath="//input[@name=\"bankDetails.transitDetails\"]")
	private WebElement TransitNumber;
	
	@FindBy(xpath = "(//input[@type=\"file\"])[3]")
	private WebElement uploadKYC;
	
	@FindBy(xpath = "(//input[@type=\"file\"])[3]")
	private WebElement uploadPassport;
	
	@FindBy(xpath = "(//input[@type=\"file\"])[3]")
	private WebElement uploadNIB;
	

	@FindBy(xpath = "//*[text()=\"Save and Next\"]")
	private WebElement saveAndNextBtn;
	
	@FindBy(xpath = "//button[@type=\"submit\"]")
	private WebElement save_btn;
	
	@FindBy(xpath = "//span[contains(text(), 'Player has been added successfully.')]")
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
		 public void clickonCalendar()
		 {
			 wait.until(ExpectedConditions.elementToBeClickable(Cal));
		Cal.click();	
		//Caldropdown.click();
		String actualMonthandYear=MonthandYear.getText();
		if(actualMonthandYear.equalsIgnoreCase("September 2007"))
		{ 
			WebElement date=driver.findElement(By.xpath("(//button[@class=\"MuiButtonBase-root MuiPickersDay-root MuiPickersDay-dayWithMargin css-mmeqe4\"])[1]"));
					date.click();
		}
		 }
		 public void uploadImage(String path) {
			 
			 Uploadpic.sendKeys(path);

			}
		 public void enterBankName(String bankname) {
				bankName.sendKeys(bankname);
			}

			public void enterBranchName(String branchname) {
				branchName.sendKeys(branchname);
			}

			public void enterBranchNumber(String branchnumber) {
				bankNumber.sendKeys(branchnumber);
			}

			public void enterAccountNumber(String accnumber) {
				Acc_Number.sendKeys(accnumber);
			}
			public void enterTransitNumber(String transitnumber)
			{
				TransitNumber.sendKeys(transitnumber);
			}
			public void uploadLicense(String path) {
				wait.until(ExpectedConditions.visibilityOf(uploadKYC));
				JavascriptExecutor js = (JavascriptExecutor) driver;

			    // Scroll the element into view
			    js.executeScript("arguments[0].scrollIntoView(true);", uploadKYC);
			    js.executeScript("arguments[0].value = '';", uploadKYC);

				uploadKYC.sendKeys(path);
				//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(normalize-space(), \"Incorrect file uploaded. Please submit the correct document.\")]")));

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
			//	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(normalize-space(), \"Incorrect file uploaded. Please submit the correct document.\")]")));

			}
				
	
		

			public void ClickOnSaveandNext() {
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", saveAndNextBtn);

				wait.until(ExpectedConditions.elementToBeClickable(saveAndNextBtn)).click();
			}
			
			public void ClickOnSave() {
		wait.until(ExpectedConditions.elementToBeClickable(save_btn));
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
			        wait.until(ExpectedConditions.visibilityOf(Success_Msg));
			        return Success_Msg.getText().trim();
			}
}
		
				
				
				