package com.qa.pageLayer;

import java.time.Duration;

import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreditsPage {
	
	private WebDriver driver;
	private WebDriverWait wait;

	public CreditsPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//button[@aria-label=\"Add Credits\"]")
	private WebElement addButton;
	
	
	public void clickOnAddIcon()
	{try {
		WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(addButton));
		btn.click();
	} catch (StaleElementReferenceException e) {
		// retry once if it went stale
		WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(addButton));
		btn.click();
	}
	}
}
