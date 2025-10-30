package com.qa.pageLayer;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.utility.ElementUtils;

public class GameListView {

	private WebDriver driver;
	private WebDriverWait wait;
	private ElementUtils utils;

	public GameListView(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
		this.utils = new ElementUtils(driver);

	}

	@FindBy(xpath = "//h4[contains(text(),\"View\")]")
	private WebElement view;
	@FindBy(xpath = "//div[contains(text(),\"Player's Settings\")]")
	private WebElement Player_Settings;
	@FindBy(xpath = "//div[contains(text(),\"Game Content\")]")
	private WebElement Game_Content;

	public void viewGame() throws InterruptedException {
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		wait.until(ExpectedConditions.visibilityOf(Player_Settings));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Player_Settings);
		
		wait.until(ExpectedConditions.visibilityOf(Game_Content));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Game_Content);
	}
}
