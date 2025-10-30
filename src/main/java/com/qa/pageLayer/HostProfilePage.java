package com.qa.pageLayer;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HostProfilePage {

	private WebDriver driver;
	private WebDriverWait wait;

	public HostProfilePage (WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		PageFactory.initElements(driver, this);
	
	}
	
		@FindBy(xpath = "//span[contains(text(),\"Logged in successfully.\")]")
		private WebElement login_successful;

		public String getSuccessMessageText() {
			wait.until(ExpectedConditions.visibilityOf(login_successful));
			return login_successful.getText().trim();
		}

	
}

