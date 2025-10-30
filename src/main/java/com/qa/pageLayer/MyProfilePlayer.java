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

	import com.qa.utility.ElementUtils;
	public class MyProfilePlayer {
		private WebDriver driver;
		private WebDriverWait wait;
		private ElementUtils utils;
		public MyProfilePlayer(WebDriver driver) {
			this.driver = driver;
			this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			PageFactory.initElements(driver, this);
			this.utils = new ElementUtils(driver);
		}

		@FindBy(xpath = "//input[@name=\"userDetails.firstName\"]")
		private WebElement First_Name;

		@FindBy(xpath = "//input[@name=\"userDetails.middleName\"]")
		private WebElement Middle_Name;

		@FindBy(xpath = "//input[@name=\"userDetails.lastName\"]")
		private WebElement Last_Name;
		@FindBy(xpath = "//input[@name=\"userDetails.username\"]")
		private WebElement username;
		@FindBy(xpath = "//input[@name=\"userDetails.email\"]")
		private WebElement Email_Address;
		@FindBy(xpath = "//input[@name=\"userDetails.mobileNumber\"]")
		private WebElement Mobile_Number;

		@FindBy(xpath = "//input[@name=\"userDetails.state\"]")
		private WebElement islanddropdown;
	
		@FindBy(xpath="(//div[@class=\"MuiInputAdornment-root MuiInputAdornment-positionEnd MuiInputAdornment-outlined MuiInputAdornment-sizeMedium css-xhyo8a\"])[2]")
		private WebElement Cal;
		@FindBy(xpath="//button[@aria-label=\"calendar view is open, switch to year view\"]")
		private WebElement Caldropdown;
		@FindBy(xpath="//div[@class=\"MuiPickersCalendarHeader-label css-8633fn\"]")
		private WebElement MonthandYear;
		@FindBy(xpath="(//button[@class=\"MuiButtonBase-root MuiPickersDay-root MuiPickersDay-dayWithMargin css-mmeqe4\"])[1]")
		private WebElement date;
		@FindBy(xpath = "(//input[@type=\"file\"])[1]")
		private WebElement Upload;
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

		@FindBy(xpath = "//span[contains(text(), 'Player has been updated successfully.')]")
		private WebElement Successful_edit;
		@FindBy(xpath="(//input[@type=\"radio\"])[4]")
		private WebElement SalaryRange;
		@FindBy(xpath="(//input[@type=\"radio\"])[8]")
		private WebElement EmploymentStatus;
		@FindBy(xpath="(//input[@type=\"radio\"])[12]")
		private WebElement SourceOfIncome;
		@FindBy(xpath="(//input[@type=\"radio\"])[16]")
		private WebElement primarysource;
		@FindBy(xpath="//button[@type=\"submit\"]")
		private WebElement save;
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
			 wait.until(ExpectedConditions.elementToBeClickable(islanddropdown));
			    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", islanddropdown);
			islanddropdown.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			islanddropdown.sendKeys(Keys.BACK_SPACE);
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
		public void editDOB()
		 {
			 wait.until(ExpectedConditions.elementToBeClickable(Cal));
		Cal.click();	
		//Caldropdown.click();
		String actualMonthandYear=MonthandYear.getText();
		if(actualMonthandYear.equalsIgnoreCase("June 2007"))
		{ 
			WebElement date=driver.findElement(By.xpath("(//button[@class=\"MuiButtonBase-root MuiPickersDay-root MuiPickersDay-dayWithMargin css-mmeqe4\"])[3]"));
					date.click();
		}
		 }
		public void edituploadImage(String path) {
			Upload.sendKeys(path);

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
		public void editSalaryRange()
		{
			SalaryRange.click();
		}
		public void editEmploymentStatus() {
			EmploymentStatus.click();
		}
		public void editSourceOfIncome()
		{
			SourceOfIncome.click();
		}
		public void clickOnprimarysource()
		{
			primarysource.click();
		}
		public void clickOnSave()
		{
			
	save.click();
		}
	
public void removeIsland()
{
	WebElement remove= driver.findElement(By.xpath("//*[@data-testid=\"CloseIcon\"]"));
	remove.click();

}



}


