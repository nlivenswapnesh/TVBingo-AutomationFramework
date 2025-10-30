package com.qa.testLayer.ProfileTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.pageLayer.DashboardPage;
import com.qa.pageLayer.LoginPage;
import com.qa.pageLayer.MyProfileHost;
import com.qa.testBase.BaseClass;
import com.qa.utility.ReadExcelFile;

public class HostProfileTest extends BaseClass {
	
	@Test(dataProvider = "EditHostDataProvider")
	public void VerifyHostProfile(String firstName, String middleName, String lastName, String email, String mobile,
			String experience, String notes, String BankName, String BranchName, String BranchNumber,
			String AccountNumber, String TransitDetail) throws Exception
	{
		String excelFilePath = System.getProperty("user.dir") + "\\TestData\\TVBingoAppData.xlsx";
		String sheetName = "HostLogin";
		String hostemail = ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 0);
		String hostpwd= ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 1);
		String licence = System.getProperty("user.dir") + "\\TestData\\Icelandic_driving_licence.jpg";
		String passport = System.getProperty("user.dir") + "\\TestData\\epassportimgpsh_fullsize_anim.jpeg";
		String NIBID = System.getProperty("user.dir") + "\\TestData\\imgpsh_fullsize_anim.png";

		LoginPage lp= new LoginPage(driver);
		lp.EnterEmailAddress(hostemail);
		lp.EnterPassword(hostpwd);
		lp.clickonLogin();
		Thread.sleep(2000);
		DashboardPage dp= new DashboardPage(driver); 
		dp.ClickOnAccountSetting();
		dp.ClickOnProfileName();
		MyProfileHost myhost= new MyProfileHost(driver);
		myhost.editFirstName(firstName);
		myhost.editMiddleName(middleName);
		myhost.editLastName(lastName);
	    myhost.editEmailAddress(hostemail);
	    myhost.editMobileNumber(mobile);
	myhost.editIsland(2);
	myhost.editExperienceLevel(3);
	myhost.editExperienceYear(experience);
	myhost.editAvailability(3);
	myhost.editnotes(notes);
	myhost.editBankName(BankName);
	myhost.editBranchName(BranchName);
	myhost.editBranchNumber(BranchNumber);
	
	myhost.editAccountNumber(AccountNumber);
	myhost.editTransitNumber(TransitDetail);
	Thread.sleep(2000);
	//myhost.removeUploadDocument();
	//myhost.confirmDeleteDocument();
	//myhost.edituploadImage(licence);
	//myhost.ClickOnSaveandNext();
	//myhost.ClickOnSaveandNext();
	myhost.ClickOnSave();
	JavascriptExecutor js = (JavascriptExecutor) driver;
	Long scrollHeight = (Long) js.executeScript("return document.body.scrollHeight;");
	System.out.println("Total scrollable height of the page: " + scrollHeight);
	}
@DataProvider(name = "EditHostDataProvider")
public Object[][] EditHostDataProvider() {

	String path = System.getProperty("user.dir") + "\\TestData\\TVBingoAppData.xlsx";
	String sheet = "EditHost";
	int rows = ReadExcelFile.getRowCount(path, sheet);
	int cols = 12;
	Object[][] data = new Object[rows - 1][cols];

	for (int i = 1; i < rows; i++) {
		for (int j = 0; j < cols; j++) {
			data[i - 1][j] = ReadExcelFile.getCellValue(path, sheet, i, j);
		}
	}
	return data;
}
	}


