package com.qa.pageLayer;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.utility.SafeActions;

public class PlayerPage {
	
	private WebDriver driver;
	private WebDriverWait wait;
	private SafeActions safe;
	
	public PlayerPage(WebDriver driver)
	{
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		this.safe = new SafeActions(driver);
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(xpath="//button[@aria-label=\"add\"]")
	private WebElement Add;
	
	private By Search = By.xpath("//input[@placeholder=\"Search…\"]");
//	@FindBy(xpath="//input[@placeholder=\"Search…\"]")
//	private WebElement Search;
	
	@FindBy(xpath="//div[@aria-label=\"Search\"]")
	private WebElement searchPlayer;
	
	@FindBy(xpath = "//a[@aria-label='View']//button[@type='button']//*[name()='svg']")
	private WebElement viewicon;
	@FindBy(xpath = "//*[@data-testid=\"EditIcon\"]")
	private WebElement Edit_btn;
	@FindBy(xpath="(//button[@type=\"button\"])[23]")
	private WebElement assign_card_btn;
	
	public void clickOnAdd()
	{ wait.until(ExpectedConditions.elementToBeClickable(Add));
		Add.click();
	}

	/*
	 * public void clickonSearch() {
	 * wait.until(ExpectedConditions.elementToBeClickable(Search)); Search.click();
	 * }
	 */
	public void searchPlayer(String Player)
	{
		/*
		 * WebElement
		 * search=wait.until(ExpectedConditions.elementToBeClickable(Search));
		 * search.clear(); search.sendKeys(Player);
		 */
		 safe.safeSendKeys(Search, Player);
	}
	public void ClickOnPlayerView()
	{
		viewicon.click();
	}
	public void ClickOnEdit() {
		/*
		 * wait.until(ExpectedConditions.elementToBeClickable(Edit_btn));
		 * Edit_btn.click();
		 */
		safe.safeClick(By.xpath("//*[@data-testid=\"EditIcon\"]"));
	}
	public void ClickOnAssignCard()
	{ wait.until(ExpectedConditions.elementToBeClickable(assign_card_btn));
		assign_card_btn.click();
	}
}
