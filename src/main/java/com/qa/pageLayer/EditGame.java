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

import com.qa.utility.ElementUtils;

public class EditGame {

	private WebDriver driver;
	private WebDriverWait wait;
	private ElementUtils utils;

	public EditGame(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		PageFactory.initElements(driver, this);
		this.utils = new ElementUtils(driver);
	}

	@FindBy(xpath = "//*[@data-testid=\"CalendarTodayIcon\"]")
	private WebElement Calendar_icon;

	@FindBy(xpath = "//*[@data-testid=\"AccessTimeIcon\"]")
	private WebElement Timeicon;
	@FindBy(xpath = "//ul[@aria-label=\"Select hours\"]")
	private WebElement Hours;
	@FindBy(xpath = "//ul[@aria-label=\"Select minutes\"]")
	private WebElement min;
	@FindBy(xpath = "//ul[@aria-label=\"Select meridiem\"]")
	private WebElement meridiem;
	@FindBy(xpath = "//input[@name=\"commission\"]")
	private WebElement commisionpercentage;

	@FindBy(xpath = "//input[@name=\"gameDuration\"]")
	private WebElement GameDuration;
	@FindBy(xpath = "//input[@name=\"perCardPrice\"]")
	private WebElement cardPrice;
	@FindBy(xpath = "//input[@name=\"prizeMoney\"]")
	private WebElement megaPrizeAmount;
	@FindBy(xpath="//button[contains(text(),'Save and Next')]")
	private WebElement saveandnext;
	@FindBy(xpath = "//*[@data-testid=\"ArrowDropDownIcon\"]")
	private WebElement arrowIcon;
	@FindBy(xpath = "//input[@name=\"setDuration\"]")
	private WebElement setIntervalDuration;

	public void EditDate(String targetMonth, String targetDay, String targetYear) {
		Calendar_icon.click();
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
			WebElement nextBtn = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='Next month']")));
			nextBtn.click();
		}

		// Now select the day
		String dayXpath = "//div[contains(@class,'MuiPickersSlideTransition-root')]//button[not(@disabled) and text()='"
				+ targetDay + "']";
		WebElement dayElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(dayXpath)));
		dayElement.click();
	}

	public void editTime(String HH, String MM, String meridiemValue) {
		Timeicon.click();

		WebElement hourElement = Hours.findElement(By.xpath(".//li[@aria-label='" + HH + " hours']"));

		hourElement.click();

		// Click on the minute (e.g., "45 minutes")
		WebElement minuteElement = min.findElement(By.xpath(".//li[@aria-label='" + MM + " minutes']"));
		
		minuteElement.click();

		// Click on AM or PM (e.g., "AM" or "PM")
		String meridiemXpath = ".//li[text()='" + meridiemValue.toUpperCase() + "']";
	    WebElement meridiemElement = meridiem.findElement(By.xpath(meridiemXpath));
wait.until(ExpectedConditions.visibilityOf(meridiemElement));
	    if (!"true".equals(meridiemElement.getAttribute("aria-selected")))
	    	 meridiemElement.click();

	}


	public void editCommistionPercentage(String commission) {
		utils.clearAndType(commisionpercentage, commission);
	}

	public void editDurationOfGame(String duration) {
		utils.clearAndType(GameDuration, duration);

	}

	public void editPerCardPrice(String price) {
		utils.clearAndType(cardPrice, price);
	}

	public void editPrizeMoney(String prizemoney) {
		utils.clearAndType(megaPrizeAmount, prizemoney);
	}

	public void editHiddenSequence(int index) {
		// Click dropdown arrow
		wait.until(ExpectedConditions.elementToBeClickable(arrowIcon)).click();

		// Wait for dropdown list
		String optionsXpath = "//ul[@role='listbox']//li";
		List<WebElement> options = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(optionsXpath)));

		if (index < options.size()) {
			options.get(index).click();
		} else {
			throw new IllegalArgumentException("Invalid index: " + index);
		}
	}
	public void editCalledNumberDuration(String callednumberduration)
	{
	
	
	JavascriptExecutor js = (JavascriptExecutor) driver;
	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",setIntervalDuration);
	
	
		utils.clearAndType(setIntervalDuration, callednumberduration);
	}
	
	public void ClickOnSaveAndNext()
	{ wait.until(ExpectedConditions.elementToBeClickable(saveandnext)).click();
		
	}
}
