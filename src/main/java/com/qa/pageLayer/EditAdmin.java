package com.qa.pageLayer;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.utility.ElementUtils;

public class EditAdmin {
	private WebDriver driver;
	private WebDriverWait wait;
	private ElementUtils utils;

	public EditAdmin(WebDriver driver) {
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
	@FindBy(xpath = "//input[@name=\"userDetails.password\"]")
	private WebElement Password_field;

	@FindBy(xpath = "//input[@name=\"userDetails.state\"]")
	private WebElement islanddropdown;
	@FindBy(xpath = "(//input[@type=\"file\"])[1]")
	private WebElement Upload;
	@FindBy(xpath = "(//input[@class=\"MuiInputBase-input MuiOutlinedInput-input MuiInputBase-inputAdornedEnd css-1gcaj83\"])[3]")
	private WebElement uploadKYC;
	@FindBy(xpath = "//input[@id=\"«r10a»\"]")
	private WebElement uploadPassport;
	@FindBy(xpath = "//input[@id=\"«rb9»\"]")
	private WebElement uploadNIB;
	
	
	@FindBy(xpath="//button[@type=\"submit\"]")
	private WebElement SaveButton;
	@FindBy(xpath="//span[contains(text(), 'Admin staff has been updated successfully.')]")
	private WebElement Successful_edit;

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

	public void editIsland(String islandName) {
		// click to focus / open dropdown
		utils.clearAndType(islanddropdown, islandName);
		
		 wait.until(ExpectedConditions.elementToBeClickable(islanddropdown)).click();
	        islanddropdown.sendKeys(Keys.CONTROL + "a");
	        islanddropdown.sendKeys(Keys.DELETE);

	        // 2. Type the island name
	        islanddropdown.sendKeys(islandName);

	        // 3. Wait for the suggestion list to appear
	        //    (adjust the locator if your suggestion items use a different tag or class)
	        By suggestionList = By.xpath("//div[contains(@class,'MuiAutocomplete-popper')]//li");
	        wait.until(ExpectedConditions.visibilityOfElementLocated(suggestionList));

	        // 4. Navigate to the first suggestion and select it
	        islanddropdown.sendKeys(Keys.ARROW_DOWN);
	        islanddropdown.sendKeys(Keys.ENTER);
	}

	public void editPassword(String pwd) {
		Password_field.sendKeys(pwd);
	}

	public void edituploadImage(String path) {
		Upload.sendKeys(path);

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
public void ClickOnSave() {
	((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block:'center', inline:'nearest'});",
            SaveButton
        );
        wait.until(ExpectedConditions.elementToBeClickable(SaveButton));
        try {
        	SaveButton.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", SaveButton);
        }
}
public String getSuccessMessageText() {
    wait.until(ExpectedConditions.visibilityOf(Successful_edit));
    return Successful_edit.getText().trim();
}

}
