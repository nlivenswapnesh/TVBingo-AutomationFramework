package com.qa.pageLayer;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Add {

	private WebDriver driver;
	private WebDriverWait wait;
	
	public Add(WebDriver driver)
	{
		this.driver= driver;
		this.wait= new WebDriverWait(driver,Duration.ofSeconds(50));
		PageFactory.initElements(driver, this);
		
		
	}
	
	@FindBy(xpath="//span[contains(text(),'Below $20,000')]")
	private WebElement SalaryRange;
	@FindBy(xpath="(//input[@type=\"radio\"])[7]")
	private WebElement EmploymentStatus;
	@FindBy(xpath="(//input[@type=\"radio\"])[11]")
	private WebElement SourceOfIncome;
	@FindBy(xpath="(//input[@type=\"radio\"])[15]")
	private WebElement primarysource;
	@FindBy(xpath="//button[@type=\"submit\"]")
	private WebElement saveandAssignCards;
	public void clickOnSalaryRange()
	{
		SalaryRange.click();
	}
	public void clickOnEmploymentStatus() {
		EmploymentStatus.click();
	}
	public void clickOnSourceOfIncome()
	{
		SourceOfIncome.click();
	}
	public void clickOnprimarysource()
	{
		primarysource.click();
	}
	public void clickOnSaveandAssign()
	{
		
		saveandAssignCards.click();
	}
}








