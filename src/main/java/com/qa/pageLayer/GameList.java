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

public class GameList {
	
	private WebDriver driver;
	private WebDriverWait wait;
	private ElementUtils utils;
	public GameList(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		PageFactory.initElements(driver, this);
		this.utils = new ElementUtils(driver);
	}
	@FindBy(xpath="//div[@role=\"rowgroup\"]")
	private WebElement Game_List;
	@FindBy(xpath="(//div[@data-field=\"gameId\"])[2]")
	private WebElement Game_Id;
	@FindBy(xpath="//input[@placeholder=\"Search…\"]")
	private WebElement Search_box;
	@FindBy(xpath="//*[@data-testid=\"VisibilityIcon\"]")
	private WebElement view_icon;
	@FindBy(xpath="//*[@data-testid=\"EditIcon\"]")
	private WebElement Edit_icon;
	@FindBy(xpath="//*[@data-testid=\"DeleteIcon\"]")
	private WebElement delete;
	@FindBy(xpath="//button[contains(text(),'Delete')]")
	private WebElement delete_btn;
	@FindBy(xpath="//*[contains(text(),'Game deleted successfully.')]")
	private WebElement gamedeleteMsg;
	@FindBy(xpath="//label[contains(text(),'From Date')]/following::button[@aria-label='Choose date'][1]")
	private WebElement CalendarfromIcon;
	@FindBy(xpath="//label[contains(text(),'To Date')]/following::button[@aria-label='Choose date']")
	private WebElement CalendarToIcon;
	
	@FindBy(xpath="(//button[@type=\"button\"])[5]")
	private WebElement filter_icon;
	@FindBy(xpath="//button[@aria-label=\"Open\"]")
	private WebElement Status_dropdown;
	@FindBy(xpath="//button[contains(text(),'Apply')]")
	private WebElement Apply_btn;
	
	public void searchGame()
	{ wait.until(ExpectedConditions.visibilityOfAllElements(Game_List));
		String recentGameId= Game_Id.getText();
		System.out.println("Extracted Game ID: " + recentGameId);
		utils.clearAndType(Search_box, recentGameId);
		
		
	}
	
	public void clickOnView()
	{
		view_icon.click();
	}
	
	public void clickOnEdit()
	{
		Edit_icon.click();
	}
	public void deleteGame()
	{
		delete.click();
		delete_btn.click();
	}
	public boolean verifyGamedeleteSuccessMessage() {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOf(gamedeleteMsg));
	        return gamedeleteMsg.isDisplayed();
	    } catch (Exception e) {
	        return false;
	    }
	}
	
	public void clickOnFilterIcon()
	{ 
		
		wait.until(ExpectedConditions.elementToBeClickable(filter_icon));
		filter_icon.click();
	}
	public void SelectfromDate(String targetMonth, String targetDay, String targetYear) {
		CalendarfromIcon.click();

	    targetMonth = targetMonth.trim().toLowerCase();
	    targetYear = targetYear.trim();

	    while (true) {
	        WebElement monthYearElement = wait.until(ExpectedConditions
	                .visibilityOfElementLocated(By.xpath("//div[contains(@class, 'MuiPickersCalendarHeader-label')]")));

	        String displayedMonthYear = monthYearElement.getText().trim();
	        System.out.println("Displayed Month-Year: " + displayedMonthYear);

	        String[] parts = displayedMonthYear.split(" ");
	        if (parts.length != 2) {
	            throw new RuntimeException("Unexpected Month-Year format: " + displayedMonthYear);
	        }

	        String displayedMonth = parts[0].trim().toLowerCase();
	        String displayedYear = parts[1].trim();

	        // Compare years first
	        int targetYearInt = Integer.parseInt(targetYear);
	        int displayedYearInt = Integer.parseInt(displayedYear);

	        int targetMonthIndex = getMonthIndex(targetMonth);
	        int displayedMonthIndex = getMonthIndex(displayedMonth);

	        if (targetMonthIndex == displayedMonthIndex && targetYearInt == displayedYearInt) {
	            System.out.println("Reached target: " + targetMonth + " " + targetYear);
	            break;
	        }

	        if (displayedYearInt > targetYearInt || 
	           (displayedYearInt == targetYearInt && displayedMonthIndex > targetMonthIndex)) {
	            // Go to previous month
	            WebElement prevBtn = wait.until(ExpectedConditions
	                    .elementToBeClickable(By.xpath("//button[@aria-label='Previous month']")));
	            prevBtn.click();
	        } else {
	            // Go to next month
	            WebElement nextBtn = wait.until(ExpectedConditions
	                    .elementToBeClickable(By.xpath("//button[@aria-label='Next month']")));
	            nextBtn.click();
	        }
	    }

	    // Click the target day
	    WebElement dayToSelect = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//button[text()='" + targetDay + "']")));
	    dayToSelect.click();
	}		
		
	public void SelectToDate(String targetMonth, String targetDay, String targetYear) {
		CalendarToIcon.click();

	    targetMonth = targetMonth.trim().toLowerCase();
	    targetYear = targetYear.trim();

	    while (true) {
	        WebElement monthYearElement = wait.until(ExpectedConditions
	                .visibilityOfElementLocated(By.xpath("//div[contains(@class, 'MuiPickersCalendarHeader-label')]")));

	        String displayedMonthYear = monthYearElement.getText().trim();
	        System.out.println("Displayed Month-Year: " + displayedMonthYear);

	        String[] parts = displayedMonthYear.split(" ");
	        if (parts.length != 2) {
	            throw new RuntimeException("Unexpected Month-Year format: " + displayedMonthYear);
	        }

	        String displayedMonth = parts[0].trim().toLowerCase();
	        String displayedYear = parts[1].trim();

	        // Compare years first
	        int targetYearInt = Integer.parseInt(targetYear);
	        int displayedYearInt = Integer.parseInt(displayedYear);

	        int targetMonthIndex = getMonthIndex(targetMonth);
	        int displayedMonthIndex = getMonthIndex(displayedMonth);

	        if (targetMonthIndex == displayedMonthIndex && targetYearInt == displayedYearInt) {
	            System.out.println("Reached target: " + targetMonth + " " + targetYear);
	            break;
	        }

	        if (displayedYearInt > targetYearInt || 
	           (displayedYearInt == targetYearInt && displayedMonthIndex > targetMonthIndex)) {
	            // Go to previous month
	            WebElement prevBtn = wait.until(ExpectedConditions
	                    .elementToBeClickable(By.xpath("//button[@aria-label='Previous month']")));
	            prevBtn.click();
	        } else {
	            // Go to next month
	            WebElement nextBtn = wait.until(ExpectedConditions
	                    .elementToBeClickable(By.xpath("//button[@aria-label='Next month']")));
	            nextBtn.click();
	        }
	    }

	    // Click the target day
	    WebElement dayToSelect = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//button[text()='" + targetDay + "']")));
	    dayToSelect.click();
	}		
	    
	
	    private int getMonthIndex(String month) {
	        switch (month.toLowerCase()) {
	            case "january": return 1;
	            case "february": return 2;
	            case "march": return 3;
	            case "april": return 4;
	            case "may": return 5;
	            case "june": return 6;
	            case "july": return 7;
	            case "august": return 8;
	            case "september": return 9;
	            case "october": return 10;
	            case "november": return 11;
	            case "december": return 12;
	            default: throw new IllegalArgumentException("Invalid month: " + month);
	        }
	    }
	    
	  public void selectStatus(int index)
	  {
	  JavascriptExecutor js = (JavascriptExecutor) driver;

	 

      // Step 1: Click the dropdown
      wait.until(ExpectedConditions.elementToBeClickable(Status_dropdown)).click();

      // Step 2: Wait briefly to allow rendering
      try {
          Thread.sleep(800);
      } catch (InterruptedException e) {
          e.printStackTrace();
      }

      // Step 3: Wait for listbox container
      wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@role='listbox']")));

      // Step 4: Get list of status options
      List<WebElement> options = wait.until(ExpectedConditions
              .visibilityOfAllElementsLocatedBy(By.xpath("//ul[@role='listbox']//li")));

      // Debug log
      for (int i = 0; i < options.size(); i++) {
          System.out.println("Index " + i + ": " + options.get(i).getText());
      }

      // Step 5: Validate index and click
      if (index >= 0 && index < options.size()) {
          WebElement option = options.get(index);
          js.executeScript("arguments[0].scrollIntoView(true);", option);
          wait.until(ExpectedConditions.elementToBeClickable(option)).click();
      } else {
          throw new IllegalArgumentException("Invalid index: " + index);
      }
}
	  
	  public void clickOnApplybutton()
	  {
		  Apply_btn.click();
	  }
}



