package com.qa.pageLayer;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	private WebDriver driver;
	private WebDriverWait wait;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//input[@name=\"email\"]")
	private WebElement EmailAddress;

	@FindBy(xpath = "//input[@name=\"password\"]")
	private WebElement Password;

	@FindBy(xpath = "//button[normalize-space()='Login']")
	private WebElement Login_btn;
	@FindBy(xpath = "//span[contains(text(),\"Logged in successfully.\")]")
	private WebElement login_successful;

	@FindBy(xpath = "//span[normalize-space()='Invalid username or password. Please try again.']")
	private WebElement error_msg;

	public void EnterEmailAddress(String Email) {
		EmailAddress.sendKeys(Email);
	}

	public void EnterPassword(String password) {
		Password.sendKeys(password);

	}

	public void clickonLogin() {
		Login_btn.click();

	}

	public String getSuccessMessageText() {
		wait.until(ExpectedConditions.visibilityOf(login_successful));
		return login_successful.getText().trim();
	}

	public String getErrorMessage() {
		try {
			return (error_msg).getText().trim();
		} catch (Exception e) {
			return "";
		}

	}
}
