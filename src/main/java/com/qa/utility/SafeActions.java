package com.qa.utility;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SafeActions {

    private WebDriver driver;
    private WebDriverWait wait;

    public SafeActions(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    // ========== SAFE CLICK ==========

    public void safeClick(By locator) {
        int attempts = 3;
        for (int i = 0; i < attempts; i++) {
            try {
                WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
                element.click();
                System.out.println("✅ Click successful with locator on attempt " + (i + 1));
                return;
            } catch (Exception e) {
                System.out.println("⚠ Retry click with locator (attempt " + (i + 1) + "): " + e.getMessage());
                if (i == attempts - 1) throw e;
            }
        }
    }

    public void safeClick(WebElement element) {
        int attempts = 3;
        for (int i = 0; i < attempts; i++) {
            try {
                wait.until(ExpectedConditions.visibilityOf(element));
                wait.until(ExpectedConditions.elementToBeClickable(element));
                element.click();
                System.out.println("✅ Click successful on WebElement at attempt " + (i + 1));
                return;
            } catch (Exception e) {
                System.out.println("⚠ Retry click on WebElement (attempt " + (i + 1) + "): " + e.getMessage());
                if (i == attempts - 1) throw e;
            }
        }
    }

    // ========== SAFE SENDKEYS ==========

    public void safeSendKeys(By locator, String text) {
        int attempts = 3;
        for (int i = 0; i < attempts; i++) {
            try {
                WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
                wait.until(ExpectedConditions.elementToBeClickable(locator));
                element.clear();
                element.sendKeys(text);
                System.out.println("✅ SendKeys successful with locator on attempt " + (i + 1));
                return;
            } catch (Exception e) {
                System.out.println("⚠ Retry sendKeys with locator (attempt " + (i + 1) + "): " + e.getMessage());
                if (i == attempts - 1) throw e;
            }
        }
    }

    public void safeSendKeys(WebElement element, String text) {
        int attempts = 3;
        for (int i = 0; i < attempts; i++) {
            try {
                wait.until(ExpectedConditions.visibilityOf(element));
                wait.until(ExpectedConditions.elementToBeClickable(element));
                element.clear();
                element.sendKeys(text);
                System.out.println("✅ SendKeys successful on WebElement at attempt " + (i + 1));
                return;
            } catch (Exception e) {
                System.out.println("⚠ Retry sendKeys on WebElement (attempt " + (i + 1) + "): " + e.getMessage());
                if (i == attempts - 1) throw e;
            }
        }
    }

    // ========== SAFE GETTEXT ==========

    public String safeGetText(By locator) {
        int attempts = 3;
        for (int i = 0; i < attempts; i++) {
            try {
                WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
                String text = element.getText();
                System.out.println("✅ getText successful with locator on attempt " + (i + 1));
                return text;
            } catch (Exception e) {
                System.out.println("⚠ Retry getText with locator (attempt " + (i + 1) + "): " + e.getMessage());
                if (i == attempts - 1) throw e;
            }
        }
        throw new RuntimeException("safeGetText failed after retries: " + locator);
    }

    public String safeGetText(WebElement element) {
        int attempts = 3;
        for (int i = 0; i < attempts; i++) {
            try {
                wait.until(ExpectedConditions.visibilityOf(element));
                String text = element.getText();
                System.out.println("✅ getText successful on WebElement at attempt " + (i + 1));
                return text;
            } catch (Exception e) {
                System.out.println("⚠ Retry getText on WebElement (attempt " + (i + 1) + "): " + e.getMessage());
                if (i == attempts - 1) throw e;
            }
        }
        throw new RuntimeException("safeGetText failed after retries on WebElement");
    }

    // ========== EXTRA (OPTIONAL) UTILITIES ==========

    // Wait for element to disappear
    public void waitForElementToDisappear(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
        System.out.println("✅ Element disappeared: " + locator);
    }

    // Safe JavaScript click
    public void safeJsClick(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        System.out.println("✅ JS Click successful for: " + locator);
    }
}
