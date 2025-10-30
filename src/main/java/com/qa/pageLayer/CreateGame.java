package com.qa.pageLayer;

import java.time.Duration;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.utility.ElementUtils;

public class CreateGame {

	
	private WebDriver driver;
	private WebDriverWait wait;
	private ElementUtils utils;
	public CreateGame(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		PageFactory.initElements(driver, this);
		this.utils = new ElementUtils(driver);
		
	}
	@FindBy(xpath="//input[@name=\"gameTitle\"]")
	private WebElement gameTitle;

	@FindBy(xpath="//*[@data-testid=\"CalendarTodayIcon\"]")
	private WebElement CalendarTodayIcon;
	
	@FindBy(xpath = "//div[@class=\"MuiPickersCalendarHeader-label css-8633fn\"]")
	private WebElement MonthandYear;
	
	@FindBy(xpath="//*[@data-testid=\"AccessTimeIcon\"]")
	private WebElement Timeicon;
	
	@FindBy(xpath="//ul[@aria-label=\"Select hours\"]")
	private WebElement Hours;
	
	@FindBy(xpath="//ul[@aria-label=\"Select minutes\"]")
	private WebElement min;
	
	@FindBy(xpath="//ul[@aria-label=\"Select meridiem\"]")
	private WebElement meridiem;
	@FindBy(xpath="//input[@name=\"commission\"]")
	private WebElement commisionpercentage;
	
	@FindBy(xpath="//input[@name=\"gameDuration\"]")
	private WebElement GameDuration;
	@FindBy(xpath="//input[@name=\"perCardPrice\"]")
	private WebElement cardPrice;
	@FindBy(xpath="//input[@name=\"prizeMoney\"]")
	private WebElement megaPrizeAmount;
	@FindBy(xpath="//button[contains(text(),'Create Game')]")
	private WebElement CreateGame_btn;
	@FindBy(xpath="//*[@data-testid=\"ArrowDropDownIcon\"]")
private WebElement arrowIcon;
	
	
	//@FindBy(xpath="//input[@value=\"Automatic Game Play\"]")
	//private String autoPlay;
	@FindBy(xpath="//input[@name=\"setDuration\"]")
	private WebElement setIntervalDuration;
	@FindBy(xpath="//button[contains(text(),'Save and Next')]")
	private WebElement saveandnext;
	@FindBy(xpath = "//span[contains(text(), 'Game settings updated successfully.')]")
	private WebElement Success_Msg;
	//@FindBy(xpath = "//div[@role='combobox']//button[@aria-label='Open']")
	//private WebElement dropdownArrowIcon;
	
	public void enterGameTitle(String title)
	{    utils.clearAndType(gameTitle, title);
		
	}
	public void clickonCalendarIcon() {
		CalendarTodayIcon.click();
	}
	
	

	public void selectDateAndTime30MinsAhead() {
	    // --- Select date ---
	    clickonCalendarIcon();
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("//div[contains(@class,'MuiPickersSlideTransition-root')]")
	    ));

	    List<WebElement> enabledDays = driver.findElements(
	        By.xpath("//div[contains(@class,'MuiPickersSlideTransition-root')]//button[not(@disabled)]")
	    );

	    if (enabledDays.isEmpty()) {
	        throw new RuntimeException("No available dates found in the calendar!");
	    }

	    enabledDays.get(0).click(); // pick first available date
	    System.out.println("📅 Date selected");

	    // --- Calculate 30 mins ahead ---
	    LocalDateTime nowPlus30 = LocalDateTime.now().plusMinutes(30);
	    String hour = String.valueOf(nowPlus30.getHour() % 12 == 0 ? 12 : nowPlus30.getHour() % 12);
	    String minute = String.format("%02d", nowPlus30.getMinute());
	    String meridiemValue = nowPlus30.getHour() >= 12 ? "PM" : "AM";

	    System.out.println("⏰ Target Time = " + hour + ":" + minute + " " + meridiemValue);

	    // --- Open Time Picker ---
	    Timeicon.click();

	    // --- Select Hour (fresh lookup) ---
	    WebElement hourElement = wait.until(ExpectedConditions
	            .elementToBeClickable(By.xpath("//li[@aria-label='" + hour + " hours']")));
	    hourElement.click();

	    // --- Select Minute (fresh lookup) ---
	    // round to nearest valid option (00, 15, 30, 45)
	    int roundedMinute = ((nowPlus30.getMinute() + 7) / 15) * 15;
	    if (roundedMinute == 60) {
	        roundedMinute = 0;
	    }
	    String roundedMinuteStr = String.format("%02d", roundedMinute);

	    try {
	        WebElement minuteElement = wait.until(ExpectedConditions
	                .elementToBeClickable(By.xpath("//li[@aria-label='" + roundedMinuteStr + " minutes']")));
	        minuteElement.click();
	    } catch (Exception e) {
	        System.out.println("⚠️ Exact minute not available, picking fallback 30");
	        WebElement fallbackMinute = wait.until(ExpectedConditions
	                .elementToBeClickable(By.xpath("//li[@aria-label='30 minutes']")));
	        fallbackMinute.click();
	    }

	    // --- Select AM/PM (fresh lookup) ---
	    WebElement meridiemElement = wait.until(ExpectedConditions
	            .elementToBeClickable(By.xpath("//li[text()='" + meridiemValue + "']")));
	    meridiemElement.click();

	    System.out.println("✅ Final Time Selected: " + hour + ":" + roundedMinuteStr + " " + meridiemValue);
	}

	
	
	

//public void selectNextAvailableDate() {
//    // Click on the calendar icon
//    clickonCalendarIcon();
//
//    // Wait for calendar to appear
//    wait.until(ExpectedConditions.visibilityOfElementLocated(
//        By.xpath("//div[contains(@class,'MuiPickersSlideTransition-root')]")
//    ));
//
//    // Get all enabled (not disabled) days
//    List<WebElement> enabledDays = driver.findElements(
//        By.xpath("//div[contains(@class,'MuiPickersSlideTransition-root')]//button[not(@disabled)]")
//    );
//
//    if (enabledDays.isEmpty()) {
//        throw new RuntimeException("No available dates found in the calendar!");
//    }
//
//    // Pick the first available day
//    WebElement nextAvailableDay = enabledDays.get(0);
//    String selectedDate = nextAvailableDay.getText();
//    nextAvailableDay.click();
//
//    System.out.println("Selected Next Available Date: " + selectedDate);
//}
//		
//	public void SelectDate(String targetMonth, String targetDay, String targetYear) {
//	    while (true) {
//	        // Dynamically fetch the calendar's current displayed month and year
//	        WebElement monthYearElement = wait.until(ExpectedConditions
//	                .visibilityOfElementLocated(By.xpath("//div[contains(@class, 'MuiPickersCalendarHeader-label')]")));
//
//	        String displayedMonthYear = monthYearElement.getText().trim(); // Example: "May 2027"
//	        System.out.println("Displayed Month-Year: " + displayedMonthYear);
//
//	        // Split displayedMonthYear
//	        String[] parts = displayedMonthYear.split(" ");
//	        if (parts.length != 2) {
//	            throw new RuntimeException("Unexpected Month-Year format: " + displayedMonthYear);
//	        }
//
//	        String displayedMonth = parts[0].trim();
//	        String displayedYear = parts[1].trim();
//
//	        if (displayedMonth.equalsIgnoreCase(targetMonth) && displayedYear.equals(targetYear)) {
//	            break; // Reached the correct month and year
//	        }
//
//	        // Click the Next month button
//	        WebElement nextBtn = wait.until(ExpectedConditions
//	                .elementToBeClickable(By.xpath("//button[@aria-label='Next month']")));
//	        nextBtn.click();
//	    }
//
//	    // Now select the day
//	    String dayXpath = "//div[contains(@class,'MuiPickersSlideTransition-root')]//button[not(@disabled) and text()='"
//	            + targetDay + "']";
//	    WebElement dayElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(dayXpath)));
//	    dayElement.click();
//}
//	public void SelectTime(String HH,String MM,String meridiemValue)
//	{
//		Timeicon.click();
//		
//		WebElement hourElement = Hours.findElement(By.xpath(".//li[@aria-label='" + HH + " hours']"));
//		wait.until(ExpectedConditions.elementToBeClickable(hourElement)).click();
//	   // hourElement.click();
//
//	    // Click on the minute (e.g., "45 minutes")
//	    WebElement minuteElement = min.findElement(By.xpath(".//li[@aria-label='" + MM + " minutes']"));
//	    wait.until(ExpectedConditions.elementToBeClickable(minuteElement)).click();
//	    //minuteElement.click();
//
//	    // Click on AM or PM (e.g., "AM" or "PM")
//	   // WebElement meridiemElement = meridiem.findElement(By.xpath(".//li[text()='" + meridiemValue.toUpperCase() + "']"));
//	    WebElement meridiemElement = meridiem.findElement(By.xpath("//li[@aria-label='PM']"));
//	    wait.until(ExpectedConditions.elementToBeClickable(meridiemElement)).click();
//	   // meridiemElement.click();
//	}
//	
	public void enterCommistionPercentage(String commission)
	{utils.clearAndType(commisionpercentage, commission);
	}
	
	public void enterDurationOfGame(String duration)
	{    utils.clearAndType(GameDuration, duration);
		
	}
	public void enterPerCardPrice(String price)
	{   utils.clearAndType(cardPrice, price);
	}
	public void enterPrizeMoney(String prizemoney)
	{utils.clearAndType(megaPrizeAmount, prizemoney);
	}
	public void clickOnCreateGame()
	{
		CreateGame_btn.click();
	}
	public void selectHiddenSequence(int index) {
	    // Click dropdown arrow
	    wait.until(ExpectedConditions.elementToBeClickable(arrowIcon)).click();

	    // Wait for dropdown list
	    String optionsXpath = "//ul[@role='listbox']//li";
	    List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(optionsXpath)));

	    if (index < options.size()) {
	        options.get(index).click();
	    } else {
	        throw new IllegalArgumentException("Invalid index: " + index);
	    }
	}

	/*
	 * public void automaticGamePlay()
	 * 
	 *
	 * WebElement radio= (WebElement) By.xpath(autoPlay); radio.click(); }
	 */
	public void enterCalledNumberDuration(String callednumberduration)
	{
		 { 
			 
			 JavascriptExecutor js = (JavascriptExecutor) driver; ((JavascriptExecutor)
				 driver).executeScript("arguments[0].scrollIntoView(true);",setIntervalDuration);
		 }
		utils.clearAndType(setIntervalDuration, callednumberduration);
	}
	
	public void ClickOnSaveAndNext()
	{ wait.until(ExpectedConditions.elementToBeClickable(saveandnext)).click();
		
	}
	public String getSuccessMessageText() {
        wait.until(ExpectedConditions.visibilityOf(Success_Msg));
        return Success_Msg.getText().trim();
}
}


	
	

	//*public void SelectDate(String month, String day, String year) {

		

