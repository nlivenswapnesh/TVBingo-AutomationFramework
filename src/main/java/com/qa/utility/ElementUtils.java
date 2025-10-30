package com.qa.utility;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ElementUtils {
	
	
	private static WebDriver driver;
    private WebDriverWait wait;

    public ElementUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(60));
    }

    
    	public void clearAndType(WebElement element, String value) {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();                        // Focus the field
            element.sendKeys(Keys.CONTROL + "a");   // Select all text
            element.sendKeys(Keys.DELETE);          // Delete it
            element.sendKeys(value);   
    	}
    }
