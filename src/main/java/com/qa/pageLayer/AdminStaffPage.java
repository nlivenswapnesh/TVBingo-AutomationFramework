package com.qa.pageLayer;

import java.time.Duration;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AdminStaffPage {
	WebDriver driver;
	WebDriverWait wait;

	public AdminStaffPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	@FindBy(xpath = "//button[@aria-label='add']")
	private WebElement addButton;

	@FindBy(xpath = "//input[@placeholder=\"Search…\"]")
	private WebElement SearchBox;

	@FindBy(xpath = "//input[@placeholder=\"Search…\"]")
	private WebElement firstAdminname;

	@FindBy(xpath = "//a[@aria-label='View']//button[@type='button']//*[name()='svg']")
	private WebElement viewicon;
	
	@FindBy(xpath = "(//button[@type=\"button\"])[24]")
	private WebElement Edit_btn;
	
	@FindBy(xpath = "(//span[contains(text(),\"Hosts\")])[1]")
	private WebElement Host;
	
	@FindBy(xpath="(//span[contains(text(),'Players')])[1]")
	private WebElement Player;
	
	@FindBy(xpath="(//span[contains(text(),'Resellers')])[1]")
	private WebElement reseller;
	
	@FindBy(xpath="(//span[contains(text(),\"Reseller Credits\")])[2]")
	private WebElement resellerCredit;

	public void ClickOnADD() 
	{
		
		
		// Always locate via the By, so you never hit a null searchContext
		try {
			WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(addButton));
			btn.click();
		} catch (StaleElementReferenceException e) {
			// retry once if it went stale
			WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(addButton));
			btn.click();
		}
	}

	private void safeClick(WebElement element, By locator) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(element)).click();
		} catch (StaleElementReferenceException e) {
			WebElement refreshedElement = wait
					.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(locator)));
			refreshedElement.click();
		}
	}

	public void ClickOnSearchBox() {
		SearchBox.click();
	}

	public void SearchandEneter(String adminName) {

		SearchBox.sendKeys(adminName);

	}

	public void ClickOnViewIconForAdmin() {

		viewicon.click();

	}

	public void ClickOnEdit() {
		Edit_btn.click();
	}
	
	public void clickOnHost()
	{ wait.until(ExpectedConditions.elementToBeClickable(Host));
		Host.click();
	}
	
	public void clickOnPlayer() {
		
		Player.click();
	}
	public void clickOnReseller()
	{
		reseller.click();
	}
	
	public void clickOnResellerCredit()
	{resellerCredit.click();
		
	}
}
