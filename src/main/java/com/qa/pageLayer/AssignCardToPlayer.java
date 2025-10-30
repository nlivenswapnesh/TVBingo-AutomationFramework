package com.qa.pageLayer;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AssignCardToPlayer {
	private WebDriver driver;
	private WebDriverWait wait;

	public AssignCardToPlayer(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//*[@data-testid='CalendarTodayIcon']")
	private WebElement Cal;

	@FindBy(xpath = "//div[@class=\"MuiPickersCalendarHeader-label css-8633fn\"]")
	private WebElement MonthandYear;
	
	@FindBy(xpath = "//input[@name=\"numberOfCards\"]")
	private WebElement numberOfCards_text;
	
	@FindBy(xpath = "//input[@name=\"amount\"]")
	private WebElement Amount_txt;
	@FindBy(xpath = "(//input[@aria-autocomplete=\"list\"])[1]")
	private WebElement paid_dropdown;
	@FindBy(xpath = "(//input[@aria-autocomplete=\"list\"])[2]")
	private WebElement paymentMode;
	@FindBy(xpath = "//input[@name=\"paymentReference\"]")
	private WebElement paymentRefrence;
	@FindBy(xpath = "//textarea[@name=\"note\"]")
	private WebElement notes;
	@FindBy(xpath="//button[contains(text(),'Save')]")
	private WebElement save_btn;

	public void clickOnCalendar() {
		Cal.click();
	}
	
	public void SelectDate() {
	    // Keep looping until we find an available date
	    while (true) {
	        // Get displayed month-year
	        WebElement monthYearElement = wait.until(ExpectedConditions
	                .visibilityOfElementLocated(By.xpath("//div[contains(@class, 'MuiPickersCalendarHeader-label')]")));

	        String displayedMonthYear = monthYearElement.getText().trim(); // Example: "May 2027"
	        System.out.println("Displayed Month-Year: " + displayedMonthYear);

	        String[] parts = displayedMonthYear.split(" ");
	        if (parts.length != 2) {
	            throw new RuntimeException("Unexpected Month-Year format: " + displayedMonthYear);
	        }

	        String displayedMonth = parts[0].trim();
	        String displayedYear = parts[1].trim();

	        // Find all visible dates in the current month (not disabled)
	        List<WebElement> dateElements = driver.findElements(By.xpath("//button[contains(@class, 'MuiPickersDay-day') and not(@disabled)]"));

	        // Check if we have any available dates
	        if (!dateElements.isEmpty()) {
	            for (WebElement dateElement : dateElements) {
	                // Click on the first available date
	                String dateText = dateElement.getText();
	                System.out.println("✅ Available date: " + dateText);
	                dateElement.click();
	                System.out.println("✅ Selected day: " + dateText);
	                return; // Exit the method after selecting the first available date
	            }
	        }

	        // If no visible dates in the current month, go to the next month
	        WebElement nextBtn = wait.until(ExpectedConditions
	                .elementToBeClickable(By.xpath("//button[@aria-label='Next month']")));
	        nextBtn.click();
	    }
	}



	/*
	 * public void SelectDate(String targetMonth, String targetDay, String
	 * targetYear) { while (true) { // Dynamically fetch the calendar's current
	 * displayed month and year WebElement monthYearElement =
	 * wait.until(ExpectedConditions .visibilityOfElementLocated(By.
	 * xpath("//div[contains(@class, 'MuiPickersCalendarHeader-label')]")));
	 * 
	 * String displayedMonthYear = monthYearElement.getText().trim(); // Example:
	 * "May 2027" System.out.println("Displayed Month-Year: " + displayedMonthYear);
	 * 
	 * // Split displayedMonthYear String[] parts = displayedMonthYear.split(" ");
	 * if (parts.length != 2) { throw new
	 * RuntimeException("Unexpected Month-Year format: " + displayedMonthYear); }
	 * 
	 * String displayedMonth = parts[0].trim(); String displayedYear =
	 * parts[1].trim();
	 * 
	 * if (displayedMonth.equalsIgnoreCase(targetMonth) &&
	 * displayedYear.equals(targetYear)) { break; // Reached the correct month and
	 * year }
	 * 
	 * // Click the Next month button WebElement nextBtn =
	 * wait.until(ExpectedConditions
	 * .elementToBeClickable(By.xpath("//button[@aria-label='Next month']")));
	 * nextBtn.click(); }
	 * 
	 * // Now select the day String dayXpath =
	 * "//div[contains(@class,'MuiPickersSlideTransition-root')]//button[not(@disabled) and text()='"
	 * + targetDay + "']"; WebElement dayElement =
	 * wait.until(ExpectedConditions.elementToBeClickable(By.xpath(dayXpath)));
	 * dayElement.click(); }
	 */

	public void enterNumberOfCards(String cards) {
		numberOfCards_text.sendKeys(cards);
	}

	public void enterAmount(String amount) {
		Amount_txt.sendKeys(amount);
	}

	public void clickONPaid() {
		wait.until(ExpectedConditions.elementToBeClickable(paid_dropdown)).click();
		
	}


	public void SelectPaymentMode(int index) {
	    // Click to open the dropdown
	    WebElement paymentModeDropdown = wait.until(ExpectedConditions.elementToBeClickable(paymentMode));
	    paymentModeDropdown.click();

	    // Wait for the options to become visible (adjust the XPath as necessary)
	    List<WebElement> paymentModeOptions = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[contains(@class, 'payment-mode-options-class')]//button")));

	    // Ensure the list has enough options
	    if (paymentModeOptions.size() > index) {
	        WebElement selectedOption = paymentModeOptions.get(index);

	        // Click the option only if it's not already selected
	        if (!selectedOption.getAttribute("class").contains("selected")) {
	            selectedOption.click();
	            System.out.println("✅ Selected Payment Mode: " + selectedOption.getText());
	        } else {
	            System.out.println("ℹ️ Payment mode already selected: " + selectedOption.getText());
	        }
	    } else {
	        System.out.println("❌ Invalid index: " + index);
	    }

	    // Optionally, add a wait to ensure the dropdown stays open long enough if necessary
	    // WebDriverWait waitToCloseDropdown = new WebDriverWait(driver, Duration.ofSeconds(2));
	    // waitToCloseDropdown.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[contains(@class, 'payment-mode-options-class')]")));
	}
	public void enterPayemetRefrenceId(String refrence) {
		paymentRefrence.sendKeys(refrence);
	}

	public void enterNotes(String note) {
		notes.sendKeys(note);
	}
	public void clickOnSave()
	{
		save_btn.click();
	}
}
