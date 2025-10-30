package com.qa.pageLayer;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.utility.ElementUtils;
import com.qa.utility.SafeActions;

public class CreateGameSetting {
	
	private WebDriver driver;
	private WebDriverWait wait;
	private ElementUtils utils;
	private SafeActions safe;
	
	public CreateGameSetting(WebDriver driver)
	{
		
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		PageFactory.initElements(driver, this);
		this.utils = new ElementUtils(driver);
		this.safe = new SafeActions(driver);
	}
	@FindBy(xpath="//*[@data-testid=\"ArrowDropDownIcon\"]")
	private WebElement arrowIcon;
	
	@FindBy(xpath="//input[@name=\"prizeName\"]")
	private WebElement titleBingoPrize;
	
	@FindBy(xpath="//input[@name=\"winnerAnnouncedDuration\"]")
	private WebElement WinnerAnnouncedDuration;
	
	
	@FindBy(xpath="//input[@name=\"tagline1\"]")
	private WebElement Tagline1;
	
	@FindBy(xpath="//input[@name=\"tagline2\"]")
	private WebElement Tagline2;
	
	@FindBy(xpath="//button[contains(text(),'Save')]")
	private WebElement save_btn;
	
	@FindBy(xpath = "//*[contains(text(),'Game settings updated successfully.')]")
	private WebElement gameSuccessMsg;
	
	public void selectHostperson(int index) {
	    // Click dropdown arrow
	   // wait.until(ExpectedConditions.elementToBeClickable(arrowIcon)).click();
		
		By arrowLocator = By.xpath("//*[@data-testid=\"ArrowDropDownIcon\"]");
        safe.safeClick(arrowLocator);  // retry-enabled click


	    // Wait for dropdown list
	    String optionsXpath = "//ul[@role='listbox']//li";
	    List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(optionsXpath)));

	    if (index < options.size()) {
	        options.get(index).click();
	    } else {
	        throw new IllegalArgumentException("Invalid index: " + index);
	    }
}
	public void enterWinnerAnnouncedDuration(String winnerDuration)
	
	{  
		 safe.safeSendKeys(WinnerAnnouncedDuration, winnerDuration);
		 utils.clearAndType(WinnerAnnouncedDuration, winnerDuration);
		
	}
	
	public void enterTitleBingoPrize(String bingoprize)
	{    utils.clearAndType(titleBingoPrize, bingoprize);
		
	}
	
	
	
	public void enterTagLine1(String tagline1)
	{  utils.clearAndType(Tagline1, tagline1);
		
	}
	public void enterTagLine2(String tagline2)
	{
		utils.clearAndType(Tagline2, tagline2);
		
	}
	public void ClickOnSave() {
		save_btn.click();
	}
	

	public boolean verifyGameUpdateSuccessMessage() {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOf(gameSuccessMsg));
	        return gameSuccessMsg.isDisplayed();
	    } catch (Exception e) {
	        return false;
	    }
	}
	
}
