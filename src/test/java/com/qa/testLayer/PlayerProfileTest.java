package com.qa.testLayer;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.pageLayer.DashboardPage;
import com.qa.pageLayer.EditPlayer;
import com.qa.pageLayer.LoginPage;
import com.qa.testBase.BaseClass;
import com.qa.utility.ReadExcelFile;

public class PlayerProfileTest extends BaseClass{
	
@Test(dataProvider="EditPlayerDataProvider")
	public void VerfifyPlayerProfile(String firstName, String middleName, String lastName, String email, String mobile,
		 String BankName, String BranchName, String BranchNumber, String AccountNumber,
			String TransitDetails) throws InterruptedException
	{
	String excelFilePath = System.getProperty("user.dir") + "\\TestData\\TVBingoAppData.xlsx";
	String sheetName = "PlayerLogin";
	String hostemail = ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 0);
	String hostpwd= ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 1);
	String licence = System.getProperty("user.dir") + "\\TestData\\Icelandic_driving_licence.jpg";
	String passport = System.getProperty("user.dir") + "\\TestData\\epassportimgpsh_fullsize_anim.jpeg";
	String NIBID = System.getProperty("user.dir") + "\\TestData\\imgpsh_fullsize_anim.png";

	LoginPage lp= new LoginPage(driver);
	lp.EnterEmailAddress(hostemail);
	lp.EnterPassword(hostpwd);
	lp.clickonLogin();

	DashboardPage dp= new DashboardPage(driver); 
	dp.ClickOnAccountSetting();
	dp.ClickOnProfileName();
	EditPlayer ep= new EditPlayer(driver);
	ep.editFirstName(firstName);
	ep.editMiddleName(middleName);
	ep.editLastName(lastName);
	ep.editEmailAddress(email);
	ep.editMobileNumber(mobile);
	
	ep.editIsland(5);
	ep.editDOB();
	ep.edituploadImage("C:\\Users\\HP\\Downloads\\kitty.jpeg");
	ep.editBankName(BankName);
	ep.editBranchName(BranchName);
	ep.editBranchNumber(BranchNumber);
	ep.editAccountNumber(AccountNumber);
	ep.editTransitNumber(TransitDetails);
	ep.edituploadLicense(passport);
	ep.edituploadLicense(licence);
	ep.ClickOnSaveandNext();
	ep.edituploadpassport(licence);
	ep.edituploadpassport(passport);
	ep.ClickOnSaveandNext();
	ep.edituploadNIBID(passport);
	ep.edituploadNIBID(NIBID);
	ep.clickOnSave();
	String actualMessage = ep.getSuccessMessageText();
	Assert.assertEquals(actualMessage, "Player has been updated successfully.",
			"Success message did not match expected text.");
	
}
@DataProvider(name = "EditPlayerDataProvider")
public Object[][] EditPlayerDataProvider() {

	String path = System.getProperty("user.dir") + "\\TestData\\TVBingoAppData.xlsx";
	String sheet = "EditPlayer";
	int rows = ReadExcelFile.getRowCount(path, sheet);
	int cols = 10;
	Object[][] data = new Object[rows - 1][cols];

	for (int i = 1; i < rows; i++) {
		for (int j = 0; j < cols; j++) {
			data[i - 1][j] = ReadExcelFile.getCellValue(path, sheet, i, j);
		}
	}
	return data;
}

}
	
	
