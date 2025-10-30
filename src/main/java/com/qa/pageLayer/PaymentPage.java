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

public class PaymentPage {
	private WebDriver driver;
	private WebDriverWait wait;
	private ElementUtils utils;

	public PaymentPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
		this.utils = new ElementUtils(driver);

	}

	
	 private By cardNumberField = By.name("cardnumber");
	 private By expiryField = By.name("exp-date"); 
	 private By cvcField = By.name("cvc");
	 
	 @FindBy(xpath = "//iframe[@title='Secure card number input frame']")
	 private WebElement cardFrame;
	 
	@FindBy(xpath="(//div[@class=\"CardNumberField-input-wrapper\"]/span/input")
	private WebElement cardNumber_txt;

	@FindBy(xpath="//input[@name=\"exp-date\"]")
	private WebElement exp_date_text;
	
	 @FindBy(xpath="//input[@name=\"cvc\"]")

	private WebElement cvc_txt;
	@FindBy(xpath = "//button[contains(text(),'Buy Now')]")
	private WebElement paynow_btn;
	@FindBy(xpath = "//*[contains(text(),'Payment initiated.')]")
	private WebElement SuccessMsg;
	
	 // By cardIframe = By.xpath("//iframe[contains(@name,'cardNumber')]"); 
	 By expiryIframe = By.xpath("//iframe[contains(@name,'cardExpiry')]"); 
	//  cvcIframe = By.xpath("//iframe[contains(@name,'cardCvc')]");
	 
	
	
	
	@FindBy(xpath="//*[text()='Thank You! Your Payment Was Successful']")
	private WebElement Success_Msg;
	
	@FindBy (xpath ="//span[text()='Reseller']")
	private WebElement clickprofile;
	
	@FindBy (xpath ="//li[text()='Logout']]")
	private WebElement logout;
	
	 public void Logout() {
		 
		 clickprofile.click();
		 logout.click();
	 }
		
	 
	 
	 public void enterCardNumber(String cardNumber) {
		    long start = System.currentTimeMillis();
		    try {
		        driver.switchTo().defaultContent(); // reset to root first

		        WebElement cardFrame = wait.until(
		            ExpectedConditions.presenceOfElementLocated(
		                By.xpath("//iframe[@title='Secure card number input frame']")
		            )
		        );

		        driver.switchTo().frame(cardFrame);

		        WebElement cardInput = wait.until(
		            ExpectedConditions.elementToBeClickable(By.name("cardnumber"))
		        );
		        cardInput.sendKeys(cardNumber);

		        System.out.println(" Card Number entered");
		    } catch (Exception e) {
		        System.err.println(" Failed to enter Card Number: " + e.getMessage());
		    } finally {
		        driver.switchTo().defaultContent();
		        logDuration("Card Number", start);
		    }
		}

		public void enterExpiryDate(String expiry) {
			long start = System.currentTimeMillis();
	        try {
	            System.out.println(" Switching to Expiry Date iframe");

	            driver.switchTo().defaultContent();

	            WebElement expiryIframe = wait.until(ExpectedConditions.presenceOfElementLocated(
	                By.xpath("//iframe[contains(@name, 'cardExpiry') or contains(@src, 'cardExpiry')]")
	            ));
	            driver.switchTo().frame(expiryIframe);

	            WebElement expiryInput = wait.until(ExpectedConditions.presenceOfElementLocated(expiryField));
	            Thread.sleep(300);
	            expiryInput.sendKeys(expiry);

	            System.out.println("✅ Expiry Date entered");
	        } catch (Exception e) {
	            System.err.println("❌ Failed to enter Expiry Date: " + e.getMessage());
	        } finally {
	            driver.switchTo().defaultContent();
	            logDuration("Expiry Date", start);
	        }
	}

	public void enterCVCNumber(String cvcnumber) {
		long start = System.currentTimeMillis();
	    try {
	        System.out.println("➡️ Searching for iframe with CVC field");
	        driver.switchTo().defaultContent();

	        // Wait for the iframe containing CVC field
	        WebElement cvcIframe = wait.until(ExpectedConditions.presenceOfElementLocated(
	            By.xpath("//iframe[contains(@name, 'cardCvc') or contains(@src, 'cardCvc')]")
	        ));

	        driver.switchTo().frame(cvcIframe);

	        // Now wait for the input field inside iframe
	        WebElement cvcInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("cvc")));
	        Thread.sleep(300);  // brief wait helps stability
	        cvcInput.clear();
	        cvcInput.sendKeys(cvcnumber);

	        System.out.println(" CVC entered");
	    } catch (Exception e) {
	        System.err.println(" Failed to enter CVC: " + e.getMessage());
	    } finally {
	        driver.switchTo().defaultContent();
	        logDuration("CVC", start);
	    }
	}

	public void clickOnPayNow() {
		paynow_btn.click();
	}

	public String verifySuccessMessage() {
		wait.until(ExpectedConditions.visibilityOf(Success_Msg));
        return Success_Msg.getText().trim();
		}
	
	private void switchToIframeWithField(By locator) {
        driver.switchTo().defaultContent(); // Always reset
        List<WebElement> iframes = driver.findElements(By.tagName("iframe"));

        for (WebElement frame : iframes) {
            driver.switchTo().defaultContent(); // Reset every loop
            driver.switchTo().frame(frame);
            if (driver.findElements(locator).size() > 0) {
                return;
            }
        }
        throw new RuntimeException("Iframe containing element not found: " + locator.toString());
    }
	private void logDuration(String action, long startTime) {
        long endTime = System.currentTimeMillis();
        long durationMillis = endTime - startTime;
        System.out.println(" " + action + " took: " + (durationMillis / 1000.0) + " seconds");
    }
	
}

