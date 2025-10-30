package com.qa.pageLayer;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.utility.ElementUtils;

public class EditReseller {
	private WebDriver driver;
	private WebDriverWait wait;
	private ElementUtils utils;

	public EditReseller(WebDriver driver) {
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
	@FindBy(xpath = "//input[@type=\"file\"]")
	private WebElement uploadpic;
	@FindBy(xpath = "//input[@name=\"addressDetails[0].addressLine1\"]")
	private WebElement addressline1;
	@FindBy(xpath = "//input[@name=\"addressDetails[0].addressLine2\"]")
	private WebElement addressline2;
	@FindBy(xpath = "//input[@name=\"addressDetails[0].state\"]")
	private WebElement IslandAddress;
	@FindBy(xpath = "//input[@name=\"addressDetails[0].pinCode\"]")
	private WebElement pincode;
	@FindBy(xpath = "(//button[@aria-label=\"add\"])[1]")
	private WebElement Address;
	@FindBy(xpath = "//input[@name=\"addressDetails[1].addressLine1\"]")
	private WebElement addAddressline1;
	@FindBy(xpath = "//input[@name=\"addressDetails[1].addressLine2\"]")
	private WebElement addAddressline2;
	@FindBy(xpath = "//input[@name=\"addressDetails[1].state\"]")
	private WebElement addIslandAddress;
	@FindBy(xpath = "//input[@name=\"addressDetails[1].pinCode\"]")
	private WebElement AddPincode;
	@FindBy(xpath = "//*[name()='svg']//*[name()='path' and contains(@d,'M6 19c0 1.')]")
	private WebElement delete_address;

	@FindBy(xpath = "//*[name()='path' and contains(@d,'M6 19c0 1.')]")
	private WebElement delete_contact_person;
	@FindBy(xpath = "//input[@name=\"contactDetails[0].contactPerson\"]")
	private WebElement Contact_person;

	@FindBy(xpath = "//input[@name=\"contactDetails[0].contactNumber\"]")
	private WebElement contact_mob;
	@FindBy(xpath = "//input[@name=\"contactDetails[0].contactEmail\"]")
	private WebElement contact_email;
	@FindBy(xpath = "//input[@name=\"contactDetails[1].contactPerson\"]")
	private WebElement AddSecondContact;
	@FindBy(xpath = "//input[@name=\"contactDetails[1].contactNumber\"]")
	private WebElement AddSecondContactMob;
	@FindBy(xpath = "//input[@name=\"contactDetails[1].contactEmail\"]")
	private WebElement AddSecondContactEmail;
	@FindBy(xpath = "(//button[@aria-label=\"add\"])[2]")
	private WebElement addSecond;
	@FindBy(xpath = "//input[@name=\"bankDetails.bankName\"]")
	private WebElement Bank_Name;
	@FindBy(xpath = "//input[@name=\"bankDetails.branchName\"]")
	private WebElement Branch_Name;
	@FindBy(xpath = "//input[@name=\"bankDetails.accountNumber\"]")
	private WebElement Acc_Number;
	@FindBy(xpath = "//input[@name=\"bankDetails.bankNumber\"]")
	private WebElement Bank_Number;
	@FindBy(xpath = "//input[@name=\"bankDetails.transitDetails\"]")
	private WebElement Transit_details;
	@FindBy(xpath="//button[@type=\"submit\"]")
	private WebElement SaveandNext;
	@FindBy(xpath = "//span[contains(text(), 'Reseller has been updated successfully.')]")
	private WebElement Success_Msg;

	public void editFirstName(String FirstName) {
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
		wait.until(ExpectedConditions.visibilityOf(Mobile_Number)).clear();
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

	public void editBusiness(String companyname) {
		
		utils.clearAndType(business, companyname);

	}

	public void editBusinessType(int index) throws InterruptedException {
		businessType.click();
		Thread.sleep(500);
		for (int i = 0; i < index; i++) {
			businessType.sendKeys(Keys.ARROW_DOWN);
			Thread.sleep(200); // Small wait between key presses
		}
		businessType.sendKeys(Keys.ENTER);
	}

	public void editBusinessCategory(int index) throws InterruptedException {

		business_category.click();

		Thread.sleep(500);
		for (int i = 0; i < index; i++) {
			business_category.sendKeys(Keys.ARROW_DOWN);
			Thread.sleep(200); // Small wait between key presses
		}
		business_category.sendKeys(Keys.ENTER);
	}

	public void editprofileimage(String path) {
		wait.until(ExpectedConditions.elementToBeClickable(uploadpic));
		uploadpic.sendKeys(path);
	}

	public void editAddressLine1(String address) {

		utils.clearAndType(addressline1, address);
	}

	public void editAddressLine2(String addresstwo) {

		utils.clearAndType(addressline2, addresstwo);
	}

	public void editslandforAddress(int index) throws InterruptedException {
		IslandAddress.click();
		Thread.sleep(500);

		for (int i = 0; i < index; i++) {
			IslandAddress.sendKeys(Keys.ARROW_DOWN);
			Thread.sleep(200); // Small wait between key presses
		}

		IslandAddress.sendKeys(Keys.ENTER);
	}

	public void editPincode(String pin) {

		utils.clearAndType(pincode, pin);
	}

	public void addsecondAddress() {
		Address.click();
	}

	public void addEnterAddressline1(String addAddress) {
		addAddressline1.sendKeys(addAddress);
	}

	public void addEnterAddressLine2(String addAdressline2) {
		addAddressline2.sendKeys(addAdressline2);
	}

	public void addSelectIslandAddress(int index) throws InterruptedException {
		addIslandAddress.click();
		Thread.sleep(500);

		for (int i = 0; i < index; i++) {
			addIslandAddress.sendKeys(Keys.ARROW_DOWN);
			Thread.sleep(200); // Small wait between key presses
		}

		addIslandAddress.sendKeys(Keys.ENTER);

	}

	public void addenterPinCode(String pincode1) {
		AddPincode.sendKeys(pincode1);
	}

	public void deleteAddress() {
		delete_address.click();
	}

	public void editContactPersonName(String contactperson) {
		wait.until(ExpectedConditions.elementToBeClickable(Contact_person));

		utils.clearAndType(Contact_person, contactperson);
	}

	public void editContactMobile(String mobile) {
	
		utils.clearAndType(contact_mob, mobile);
	}

	public void editContactEmail(String email) {
		utils.clearAndType(contact_email, email);

	}

	public void editSecondContactPerson(String SecondPerson) {
		AddSecondContact.sendKeys(SecondPerson);
	}

	public void editSecondContactPersonMobile(String SecondPersonMobile) {
		AddSecondContactMob.sendKeys(SecondPersonMobile);
	}

	public void editSecondContactPersonEmail(String SecondPersonEmail) {
		AddSecondContactEmail.sendKeys(SecondPersonEmail);
	}

	public void AddSecondContactPerson() {
		addSecond.click();
	}

	public void deleteAddedContactPerson() {
		wait.until(ExpectedConditions.elementToBeClickable(delete_contact_person));
		delete_contact_person.click();
	}

	public void editBankName(String bankname) {

		utils.clearAndType(Bank_Name, bankname);

	}

	public void editBranchName(String branchname) {

		utils.clearAndType(Branch_Name, branchname);
	}

	public void editAccountNumber(String acc) {
		
		utils.clearAndType(Acc_Number, acc);
	}

	public void editBankNumber(String banknumber) {

		utils.clearAndType(Bank_Number, banknumber);
	}

	public void editTransitDetails(String transit) {

		utils.clearAndType(Transit_details, transit);
	}
	public void clickonSaveandNext()
	{
		SaveandNext.click();
	}
	public String getSuccessMessageText() {
        wait.until(ExpectedConditions.visibilityOf(Success_Msg));
        return Success_Msg.getText().trim();
}

}