package com.qa.pageLayer;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.utility.ElementUtils;

public class PurchaseCardsPage {
	private WebDriver driver;
	private WebDriverWait wait;
	private ElementUtils utils;

	public PurchaseCardsPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
		this.utils = new ElementUtils(driver);

	}
	@FindBy(xpath="//*[@data-testid=\"CalendarTodayIcon\"]")
	private WebElement CalendarTodayIcon;
	@FindBy(xpath="//*[@data-testid=\"AddIcon\"]")
	private WebElement AddIcon;
	@FindBy(xpath="//button[contains(text(),'Proceed to Purchase')]")
	private WebElement purchase_btn;
	public void clickonCalendarIcon() {
		CalendarTodayIcon.click();
	}
	public void SelectDate(String targetMonth, String targetDay, String targetYear) {
	    while (true) {
	        // Dynamically fetch the calendar's current displayed month and year
	        WebElement monthYearElement = wait.until(ExpectedConditions
	                .visibilityOfElementLocated(By.xpath("//div[contains(@class, 'MuiPickersCalendarHeader-label')]")));

	        String displayedMonthYear = monthYearElement.getText().trim(); // Example: "May 2027"
	        System.out.println("Displayed Month-Year: " + displayedMonthYear);

	        // Split displayedMonthYear
	        String[] parts = displayedMonthYear.split(" ");
	        if (parts.length != 2) {
	            throw new RuntimeException("Unexpected Month-Year format: " + displayedMonthYear);
	        }

	        String displayedMonth = parts[0].trim();
	        String displayedYear = parts[1].trim();

	        if (displayedMonth.equalsIgnoreCase(targetMonth) && displayedYear.equals(targetYear)) {
	            break; // Reached the correct month and year
	        }

	        // Click the Next month button
	        WebElement nextBtn = wait.until(ExpectedConditions
	                .elementToBeClickable(By.xpath("//button[@aria-label='Next month']")));
	        nextBtn.click();
	    }
	    String dayXpath = "//div[contains(@class,'MuiPickersSlideTransition-root')]//button[not(@disabled) and text()='"
	            + targetDay + "']";
	    WebElement dayElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(dayXpath)));
	    dayElement.click();
	
}
	public void clickOnAddIcon() throws InterruptedException
	{
		for (int i = 0; i < 5; i++) {
			AddIcon.click();
        Thread.sleep(300); // slight delay to mimic user interaction
    }

    System.out.println("✅ Clicked '+' button 5 times");
}
	
	public void clickOnPurchaseCardbutton()
	{
		purchase_btn.click();
	}
	}

