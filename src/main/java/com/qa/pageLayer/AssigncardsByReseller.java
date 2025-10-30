package com.qa.pageLayer;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AssigncardsByReseller {

    private WebDriver driver;
    private WebDriverWait wait;

    public AssigncardsByReseller(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // Page Elements
    @FindBy(xpath = "//a[contains(., \"Buy More credits\")]")
    private WebElement buymoreCredit;

    @FindBy(xpath = "//*[@data-testid=\"ArrowDropDownIcon\"]")
    private WebElement dropdown;

    @FindBy(xpath = "//*[@data-testid='CalendarTodayIcon']")
    private WebElement calendarIcon;

    @FindBy(xpath = "//div[@class=\"MuiPickersCalendarHeader-label css-8633fn\"]")
    private WebElement monthYearLabel;

    @FindBy(xpath = "//input[@name=\"numberOfCards\"]")
    private WebElement numberOfCardsText;

    @FindBy(xpath = "//input[@name=\"amount\"]")
    private WebElement amountText;

    @FindBy(xpath = "(//input[@aria-autocomplete=\"list\"])[1]")
    private WebElement paidDropdown;

    @FindBy(xpath = "(//input[@aria-autocomplete=\"list\"])[2]")
    private WebElement paymentMode;

    @FindBy(xpath = "//input[@name=\"paymentReference\"]")
    private WebElement paymentReference;

    @FindBy(xpath = "//textarea[@name=\"note\"]")
    private WebElement notes;

    @FindBy(xpath = "//button[contains(text(),'Save')]")
    private WebElement saveButton;

    // Actions

    public void clickOnCalendar() {
        waitUntilClickable(calendarIcon).click();
    }

    public void clickOnBuyMoreCredit() {
        waitUntilClickable(buymoreCredit).click();
    }

    public void clickOnDropDown() {
        try {
            WebElement dropdownElement = waitUntilClickable(dropdown);

            // Get dropdown position and viewport height
            int dropdownTopPosition = dropdownElement.getLocation().getY();
            int viewportHeight = ((Long) ((JavascriptExecutor) driver).executeScript("return window.innerHeight")).intValue();
            int dropdownHeight = dropdownElement.getSize().getHeight();

            // Decide dropdown direction
            if (dropdownTopPosition + dropdownHeight > viewportHeight) {
                System.out.println("Dropdown might open upwards due to lack of space.");
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dropdownElement);
            } else {
                System.out.println("Dropdown will open downward.");
            }

            dropdownElement.click();
        } catch (Exception e) {
            System.out.println("❌ Error while interacting with the dropdown: " + e.getMessage());
        }
    }

    public void selectPlayer(String playerName) {
        try {
            // Wait for the dropdown to be visible and clickable
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30)); // Increase wait time
            WebElement player = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//ul[contains(@class, 'MuiAutocomplete-list')]//li[contains(text(), '" + playerName + "')]")));
            player.click();
            System.out.println("✅ Player selected: " + playerName);
        } catch (TimeoutException e) {
            System.out.println("❌ Timeout: Player list not visible or not clickable.");
        }
    }

    public void selectDate(String targetMonth, String targetDay, String targetYear) {
        try {
            // Wait for the calendar to be visible
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30)); // Increased wait time
            WebElement calendarElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class, 'MuiPickersCalendarHeader-label')]")));

            // Loop to find the target month
            while (true) {
                String displayedMonthYear = calendarElement.getText().trim();
                String[] parts = displayedMonthYear.split(" ");
                String displayedMonth = parts[0];
                String displayedYear = parts[1];

                if (displayedMonth.equalsIgnoreCase(targetMonth) && displayedYear.equals(targetYear)) {
                    break;
                }

                // Click on the "Next month" button if necessary
                WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='Next month']")));
                nextBtn.click();
            }

            // Now wait for the specific day to become visible and clickable
            String dateXpath = "//div[contains(@class, 'MuiPickersCalendar-root')]//button[not(@disabled) and text()='" + targetDay + "']";
            WebElement targetDate = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(dateXpath)));
            targetDate.click();
            System.out.println("✅ Date selected: " + targetDay + " " + targetMonth + " " + targetYear);
        } catch (TimeoutException e) {
            System.out.println("❌ Timeout: Unable to find or select the date.");
        }
    }


    public void enterNumberOfCards(String cards) {
        numberOfCardsText.sendKeys(cards);
    }

    public void enterAmount(String amount) {
        amountText.sendKeys(amount);
    }

    public void clickOnPaid(int index) {
        waitUntilClickable(paidDropdown).click();
    }

    public void selectPaymentMode(int index) {
        waitUntilClickable(paymentMode).click();
    }

    public void enterPaymentReferenceId(String reference) {
        paymentReference.sendKeys(reference);
    }

    public void enterNotes(String note) {
        notes.sendKeys(note);
    }

    public void clickOnSave() {
        waitUntilClickable(saveButton).click();
    }

    // Helper method to handle waiting for elements to be clickable
    private WebElement waitUntilClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }
}
