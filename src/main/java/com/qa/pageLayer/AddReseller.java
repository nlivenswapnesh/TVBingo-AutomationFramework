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

public class AddReseller {

	private WebDriver driver;
	private WebDriverWait wait;

	public AddReseller(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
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
	@FindBy(xpath = "//input[@name=\"businessDetails.businessName\"]")
	private WebElement business;
	@FindBy(xpath = "(//input[@aria-autocomplete=\"list\"])[2]")
	private WebElement businessType;
	@FindBy(xpath = "(//input[@aria-autocomplete=\"list\"])[3]")
	private WebElement business_category;
	@FindBy(xpath = "(//input[@aria-autocomplete=\"list\"])[4]")
	private WebElement reseller_type;
	@FindBy(xpath = "//input[@name=\"userDetails.password\"]")
	private WebElement Password_field;
	@FindBy(xpath = "//button[@title=\"Clear\"]")
	private WebElement Clear;
	@FindBy(xpath = "(//input[@aria-autocomplete=\"list\"])[5]")
	private WebElement userRole;
	@FindBy(xpath = "(//input[@class=\"MuiInputBase-input MuiOutlinedInput-input MuiInputBase-inputAdornedEnd css-1gcaj83\"])[2]")
	private WebElement uploadpic;
	@FindBy(xpath = "//input[@name=\"addressDetails[0].addressLine1\"]")
	private WebElement addressline1;
	@FindBy(xpath = "//input[@name=\"addressDetails[0].addressLine2\"]")
	private WebElement addressline2;
	@FindBy(xpath = "//input[@name=\"addressDetails[0].pinCode\"]")
	private WebElement pincode;
	@FindBy(xpath = "(//button[@aria-label=\"add\"])[1]")
	private WebElement Address;
	@FindBy(xpath="//input[@name=\"addressDetails[0].state\"]")
	private WebElement IslandAddress;
	@FindBy(xpath="//input[@name=\"addressDetails[1].addressLine1\"]")
	private WebElement addAddressline1;
	@FindBy(xpath="//input[@name=\"addressDetails[1].addressLine2\"]")
	private WebElement addAddressline2;
	@FindBy(xpath="//input[@name=\"addressDetails[1].state\"]")
	private WebElement addIslandAddress;
	@FindBy(xpath="//input[@name=\"addressDetails[1].pinCode\"]")
	private WebElement AddPincode;
	@FindBy(xpath = "//*[name()='svg']//*[name()='path' and contains(@d,'M6 19c0 1.')]")
	private WebElement delete_address;
	
	@FindBy(xpath = "(//*[name()='path'])[37]")
	private WebElement delete_contact_person;
	@FindBy(xpath = "//input[@name=\"contactDetails[0].contactPerson\"]")
	private WebElement Contact_person;

	@FindBy(xpath = "//input[@name=\"contactDetails[0].contactNumber\"]")
	private WebElement contact_mob;
	@FindBy(xpath="//input[@name=\"contactDetails[0].contactEmail\"]")
	private WebElement contact_email;
@FindBy(xpath="//input[@name=\"contactDetails[1].contactPerson\"]")
private WebElement AddSecondContact;
@FindBy(xpath="//input[@name=\"contactDetails[1].contactNumber\"]")
private WebElement AddSecondContactMob;
@FindBy(xpath="//input[@name=\"contactDetails[1].contactEmail\"]")
private WebElement AddSecondContactEmail;
@FindBy(xpath="(//button[@aria-label=\"add\"])[2]")
private WebElement addSecond;
@FindBy(xpath="//input[@name=\"bankDetails.bankName\"]")
private WebElement Bank_Name;
@FindBy(xpath="//input[@name=\"bankDetails.branchName\"]")
private WebElement Branch_Name;
@FindBy(xpath="//input[@name=\"bankDetails.accountNumber\"]")
private WebElement Acc_Number;
@FindBy(xpath="//input[@name=\"bankDetails.bankNumber\"]")
private WebElement Bank_Number;
@FindBy(xpath="//input[@name=\"bankDetails.transitDetails\"]")
private WebElement Transit_details;
@FindBy(xpath="//button[@type=\"submit\"]")
private WebElement SaveandNext;
@FindBy(xpath = "//span[contains(text(), 'Reseller has been added successfully.')]")
private WebElement Success_Msg;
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

	public void enterBusiness(String companyname) {
		business.sendKeys(companyname);

	}

	public void selectBusinessType(int index) throws InterruptedException {
		businessType.click();
		Thread.sleep(500);
		for (int i = 0; i < index; i++) {
			businessType.sendKeys(Keys.ARROW_DOWN);
			Thread.sleep(200); // Small wait between key presses
		}
		businessType.sendKeys(Keys.ENTER);
	}

	public void selectBusinessCategory(int index) throws InterruptedException {

		business_category.click();

		Thread.sleep(500);
		for (int i = 0; i < index; i++) {
			business_category.sendKeys(Keys.ARROW_DOWN);
			Thread.sleep(200); // Small wait between key presses
		}
		business_category.sendKeys(Keys.ENTER);
	}

	public void selectResellerType(int index) throws InterruptedException {
		reseller_type.click();
		Thread.sleep(500);
		for (int i = 0; i < index; i++) {
			reseller_type.sendKeys(Keys.ARROW_DOWN);
			Thread.sleep(200); // Small wait between key presses
		}
		reseller_type.sendKeys(Keys.ENTER);

	}

	public void enterPassword(String pwd) {
		Password_field.sendKeys(pwd);
	}

	public void selectUserRole(int index) throws InterruptedException {
		
		
		userRole.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		userRole.sendKeys(Keys.BACK_SPACE);

	userRole.click();
		for (int i = 0; i < index; i++) {
			userRole.sendKeys(Keys.ARROW_DOWN);
			Thread.sleep(200); // Small wait between key presses
		}
		userRole.sendKeys(Keys.ENTER);

	}

	public void uploadprofileimage(String path) {
		wait.until(ExpectedConditions.elementToBeClickable(uploadpic));
		uploadpic.sendKeys(path);
	}

	public void enterAddressLine1(String address) {
		addressline1.sendKeys(address);
	}

	public void enterAddressLine2(String addresstwo) {
		addressline2.sendKeys(addresstwo);
	}

	public void selectIslandforAddress(int index) throws InterruptedException {
		IslandAddress.click();
		Thread.sleep(500);

		for (int i = 0; i < index; i++) {
			IslandAddress.sendKeys(Keys.ARROW_DOWN);
			Thread.sleep(200); // Small wait between key presses
		}

		IslandAddress.sendKeys(Keys.ENTER);
	}

	public void enterPincode(String pin) {
		pincode.sendKeys(pin);
	}
	public void addsecondAddress()
	{
		Address.click();
	}
 public void addEnterAddressline1(String addAddress)
{
	 addAddressline1.sendKeys(addAddress);
	}
 public void addEnterAddressLine2(String addAdressline2)
 {
	 addAddressline2.sendKeys(addAdressline2);
 }
 public void addSelectIslandAddress(int index) throws InterruptedException
 {addIslandAddress.click();
	Thread.sleep(500);

	for (int i = 0; i < index; i++) {
		addIslandAddress.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(200); // Small wait between key presses
	}

	addIslandAddress.sendKeys(Keys.ENTER);
	 
 }
 public void addenterPinCode(String pincode1)
 {
	 AddPincode.sendKeys(pincode1);
 }
	public void deleteAddress() {
		delete_address.click();
	}
	

	public void enterContactPersonName(String contactperson) {
		wait.until(ExpectedConditions.elementToBeClickable(Contact_person));
		Contact_person.sendKeys(contactperson);
	}

	public void enterContactMobile(String mobile) {
		contact_mob.sendKeys(mobile);
	}
	public void enterContactEmail(String email)
	{
		contact_email.sendKeys(email);
	}
	public void enterSecondContactPerson(String SecondPerson)
	{
		AddSecondContact.sendKeys(SecondPerson);
	}
	public void enterSecondContactPersonMobile(String SecondPersonMobile)
	{
		AddSecondContactMob.sendKeys(SecondPersonMobile);
	}
	public void enterSecondContactPersonEmail(String SecondPersonEmail)
	{
		AddSecondContactEmail.sendKeys(SecondPersonEmail);
	}
	public void AddSecondContactPerson()
	{
		addSecond.click();
	}
	public void deleteAddedContactPerson()
	{
		delete_contact_person.click();
	}
	public void enterBankName(String bankname)
	{
		Bank_Name.sendKeys(bankname);
	}
	public void enterBranchName(String branchname)
	{
		Branch_Name.sendKeys(branchname);
	}
	public void enterAccountNumber(String acc)
	{
		Acc_Number.sendKeys(acc);
	}
	public void enterBankNumber(String banknumber)
	{
		Bank_Number.sendKeys(banknumber);
	}
	public void enterTransitDetails(String transit)
	{
		Transit_details.sendKeys(transit);
	}
	public void clickonSaveandNext()
	{
		SaveandNext.click();
	}
	public String getSuccessMessageText() {
        wait.until(ExpectedConditions.visibilityOf(Success_Msg));
        return Success_Msg.getText().trim();
}
	public void uploadBusinessLicense()
	{
		
	}
}

