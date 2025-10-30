package com.qa.pageLayer;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.utility.ElementUtils;

public class AssignCreditByReseller {
	private WebDriver driver;
	private WebDriverWait wait;
	private ElementUtils utils;
	public AssignCreditByReseller(WebDriver driver)
	{
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		PageFactory.initElements(driver, this);
		this.utils = new ElementUtils(driver);
		
	}
	@FindBy(xpath="//input[@name=\"amount\"]")
	private WebElement amount_txt;
	/*
	 * @FindBy(xpath="//input[@name=\"commission\"]") private WebElement
	 * commission_txt;
	 * 
	 * @FindBy(xpath="//input[@name=\"creditAmount\"]") private WebElement
	 * credit_amount;
	 */
	/*
	 * @FindBy(xpath="(//*[@data-testid=\"ArrowDropDownIcon\"])[2]") private
	 * WebElement paid;
	 */
@FindBy(xpath="//input[@name=\"paymentMode\"]")
private WebElement payment_mode;
@FindBy(xpath="//input[@name=\"paymentReference\"]")
private WebElement payment_reference;
@FindBy(xpath="//textarea[@name=\"note\"]")
private WebElement notes;
@FindBy(xpath = "//*[contains(text(),'Payment initiated.')]") private
WebElement SuccessMsg;
/*
 * @FindBy(xpath="//button[contains(text(),'Assign')]") private WebElement
 * assign;
 */
/*
 
 * 
 * @FindBy(xpath="//input[@name=\"resellerId\"]") private WebElement
 * ResellerDropdown;
 */
/*
 * @FindBy(xpath="(//button[@aria-label=\"Clear\"])[2]") private WebElement
 * clear;
 */

@FindBy(xpath="//button[text()='Save']")
private WebElement save_btn;

	public void enterAmount(String amount)
	{
		amount_txt.sendKeys(amount);
	}
	/*
	 * public void enterCommission(String commission) {
	 * utils.clearAndType(commission_txt, commission); } public void
	 * enterCreditAmount(String credit) { credit_amount.sendKeys(credit); }
	 */
	
	
	/*
	 * public void selectPaidoption(int index) throws InterruptedException { try {
	 * if (clear.isDisplayed() && clear.isEnabled()) { clear.click();
	 * Thread.sleep(300); } } catch (Exception e) {
	 * System.out.println("Clear button not visible. Skipping clear."); }
	 * 
	 * // Step 2: Open the dropdown
	 * wait.until(ExpectedConditions.elementToBeClickable(paid)).click();
	 * Thread.sleep(500); // Allow dropdown options to load
	 * 
	 * // Step 3: Get all dropdown options and click the one at given index //
	 * Assuming the dropdown items are rendered as elements with role='option'
	 * java.util.List<WebElement> options = driver.findElements(
	 * By.xpath("//ul[contains(@role,'listbox')]//li[contains(@role,'option')]") );
	 * 
	 * if (index < options.size()) { options.get(index).click(); } else { throw new
	 * IllegalArgumentException("Invalid dropdown index: " + index); } }
	 */
	
	
	public void selectPaymentMode() {
		payment_mode.click();
		WebElement option = wait.until(ExpectedConditions
			       .visibilityOfElementLocated(By.xpath("//*[text()='Online Payment']")));
		option.click();
		
	}
	
	/*
	 * public void selectPaymentMode(int index) throws InterruptedException { try {
	 * // Check visibility before interacting if (payment_mode.isDisplayed() &&
	 * payment_mode.isEnabled()) { payment_mode.click(); Thread.sleep(300); // allow
	 * dropdown to open
	 * 
	 * for (int i = 0; i < index; i++) { payment_mode.sendKeys(Keys.ARROW_DOWN);
	 * Thread.sleep(200); // small wait between key presses }
	 * 
	 * payment_mode.sendKeys(Keys.ENTER); } else { System.out.
	 * println("Payment Mode dropdown is not visible, skipping selection."); } }
	 * catch (Exception e) {
	 * System.out.println("Payment Mode field is not interactable: " +
	 * e.getMessage()); } }
	 */
	/*
	 * public void enterPaymentRefrenceId(String refrence) {
	 * payment_reference.sendKeys(refrence); }
	 */
	public void enterNote(String note)
	{
		
		notes.sendKeys(note);
	}
	
	
	
	/*
	 * public void ClickOnAssign() { assign.click(); }
	 */
	  public boolean verifySuccessMessage() { 
	  try { 
		  WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	  
	  wait.until(ExpectedConditions.visibilityOf(SuccessMsg)); return
	  SuccessMsg.isDisplayed();
	  } 
	  catch (Exception e) {
		  return false;
		  } 
	  }
	 
	/*
	 * public void selectReseller(int index) throws InterruptedException {
	 * wait.until(ExpectedConditions.elementToBeClickable(ResellerDropdown)).click()
	 * ;
	 * 
	 * for (int i = 0; i < index; i++) { ResellerDropdown.sendKeys(Keys.ARROW_DOWN);
	 * Thread.sleep(200); // Small wait between key presses }
	 * 
	 * ResellerDropdown.sendKeys(Keys.ENTER); }
	 */
	public boolean isPaymentModeVisible() {
	    try {
	        return payment_mode.isDisplayed() && payment_mode.isEnabled();
	    } catch (Exception e) {
	        return false;
	    }
	}

	public boolean isPaymentReferenceVisible() {
	    try {
	        return payment_reference.isDisplayed() && payment_reference.isEnabled();
	    } catch (Exception e) {
	        return false;
	    }
	}
	public void clickOnSave()
	{
		save_btn.click();
	
	}
	}


