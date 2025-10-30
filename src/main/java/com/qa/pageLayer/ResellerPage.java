package com.qa.pageLayer;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.utility.ElementUtils;

public class ResellerPage {

	private WebDriver driver;
	private WebDriverWait wait;
	private ElementUtils utils;
	public ResellerPage(WebDriver driver)
	{
		this.driver=driver;
		this.wait= new WebDriverWait(driver,Duration.ofSeconds(20));
		PageFactory.initElements(driver, this);
		this.utils = new ElementUtils(driver);
	}
	@FindBy(xpath="//button[@aria-label=\"add\"]")
	private WebElement Add;
	@FindBy(xpath="//input[@type=\"search\"]")
	private WebElement search;
	@FindBy(xpath = "//a[@aria-label='View']//button[@type='button']//*[name()='svg']")
	private WebElement viewicon;
	@FindBy(xpath = "//a[@aria-label='Edit']//button[@type='button']//*[name()='svg']")
	private WebElement Edit_btn;
	@FindBy(xpath="(//*[@data-testid=\"StyleOutlinedIcon\"])[1]")
	private WebElement assign_credit;
	
	public void clickOnAdd()
	{ wait.until(ExpectedConditions.elementToBeClickable(Add));
		Add.click();
	}
	public void clickOnSearch()
	{wait.until(ExpectedConditions.elementToBeClickable(search));
		search.click();
		
	}
	public void enterResellerName(String reseller)
	{
		search.sendKeys(reseller);
	}
	public void ClickOnResellerView()
	{ wait.until(ExpectedConditions.elementToBeClickable(viewicon));
		viewicon.click();
	}
	public void ClickOnEdit() {
		wait.until(ExpectedConditions.elementToBeClickable(Edit_btn));
		Edit_btn.click();
	}
	public void clickOnAssignCredit()
	{wait.until(ExpectedConditions.elementToBeClickable(assign_credit));
		assign_credit.click();
	}
}
