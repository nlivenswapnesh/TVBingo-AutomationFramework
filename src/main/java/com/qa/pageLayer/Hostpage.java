package com.qa.pageLayer;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Hostpage {

	private WebDriver driver;
	private WebDriverWait wait;

	public Hostpage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//button[@aria-label=\"add\"]")
	private WebElement AddHost;
//	@FindBy(xpath = "//input[@placeholder=\"Search…\"]")
//	private WebElement SearchBox;
	
	
	By SearchBox = By.xpath("//input[@placeholder=\"Search…\"]");
	By searchHost= By.xpath("//input[@type=\"search\"]");
//	@FindBy(xpath="//input[@type=\"search\"]")
//	private WebElement searchHost;
	@FindBy(xpath = "//a[@aria-label='View']//button[@type='button']//*[name()='svg']")
	private WebElement viewicon;
	@FindBy(xpath = "(//button[@type=\"button\"])[24]")
	private WebElement Edit_btn;
	
	
	public void AddHostPerson()
	{
		AddHost.click();
		
	}
	public void ClickOnsearchBox()
	{
		wait.until(ExpectedConditions.elementToBeClickable(SearchBox));
		WebElement box = driver.findElement(SearchBox);
		box.click();
		//((WebElement) SearchBox).click();
	}
	
	public void SearchandEneter(String firstName)
	{
		wait.until(ExpectedConditions.elementToBeClickable(searchHost));
		WebElement search = driver.findElement(searchHost);
		search.click();
		
	//	((WebElement) searchHost).sendKeys(firstName);
	}
	public void ClickOnHostView()
	{
		viewicon.click();
	}
	public void ClickOnEdit() {
		Edit_btn.click();
	}
}
