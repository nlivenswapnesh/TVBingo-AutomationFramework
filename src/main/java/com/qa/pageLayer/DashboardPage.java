package com.qa.pageLayer;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.utility.SafeActions;

public class DashboardPage {

	WebDriver driver;
	private WebDriverWait wait;
	private SafeActions safe;

	public DashboardPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		this.safe = new SafeActions(driver);
	}

	@FindBy(xpath = "//p[contains(@class,'user_name')]")
	private WebElement profileNameElement;
	@FindBy(xpath = "//button[@aria-label='Account settings']")
	private WebElement Account_setting;
	@FindBy(xpath = "//span[contains(text(),\"Logged in successfully.\")]")
	private WebElement login_successful;
	@FindBy(xpath = "(//li[@aria-label=\"Users\"])[2]")
	private WebElement usersLinkLocator;

	@FindBy(xpath="//li[normalize-space()='My Profile']")
	private WebElement profileName;
	@FindBy(xpath = "(//li[@role=\"menuitem\"])[3]")
	private WebElement logout;
	//*[@data-testid="LiveTvIcon"][1]
@FindBy(xpath="/html/body/div/div/div/div[2]/div/nav/ul/li[3]/a")
private WebElement Tvbingoshow;
@FindBy(xpath="//span[text()='Create Game']")
private WebElement CreateGame;

@FindBy(xpath="(//*[@data-testid=\"StyleOutlinedIcon\"])[2]")
private WebElement assign_credit;
@FindBy(xpath="(//*[@data-testid=\"PriceChangeIcon\"])[2]")
private WebElement purchase_card;
@FindBy(xpath="(//*[@data-testid=\"StyleOutlinedIcon\"])[2]")
private WebElement assign_cards;
	public String getProfileName() {

		return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(profileNameElement))).getText();
	}

	public void ClickOnAccountSetting() {
		wait.until(ExpectedConditions.invisibilityOf(login_successful));
		//((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Account_setting);


	Account_setting.click();
	
			
			
	}

	public void ClickonUserSection() {
		try {
	        // Wait until visible
	        wait.until(ExpectedConditions.visibilityOf(usersLinkLocator));
	        System.out.println("Is User Section visible? : " + usersLinkLocator.isDisplayed());

	        // Scroll into view
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", usersLinkLocator);
	        Thread.sleep(500); // short wait after scroll

	        // Wait for clickability and click
	        wait.until(ExpectedConditions.elementToBeClickable(usersLinkLocator)).click();
	    } catch (Exception e) {
	        // JavaScript click fallback
	        try {
	            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", usersLinkLocator);
	        } catch (Exception jsEx) {
	            System.out.println("Failed to click on user section: " + jsEx.getMessage());
	            throw jsEx;
	        }
	    }
	}
	public void clickOnTVBingoShow()
	
	{
		wait.until(ExpectedConditions.elementToBeClickable(Tvbingoshow)).click();
	}
	
	public void clickOnCreateGame()
	{
		wait.until(ExpectedConditions.elementToBeClickable(CreateGame)).click();
	}
	
	public String getSuccessMessageText() {
		wait.until(ExpectedConditions.visibilityOf(login_successful));
		return login_successful.getText().trim();
	}
	
	public void ClickOnProfileName()
	{ wait.until(ExpectedConditions.visibilityOf(profileName));
		profileName.click();
	}
	public void ClickOnLogOut() {
		wait.until(ExpectedConditions.elementToBeClickable(logout)).click();
	}
	public void clickOnAssignCredit()
	{
		assign_credit.click();
	}
	public void clickOnPurchaseCard()
	{
		purchase_card.click();
	}
	
	public void ClickOnAssignCards()
	{
		safe.safeClick(assign_cards);
		//assign_cards.click();
	}
	
}
