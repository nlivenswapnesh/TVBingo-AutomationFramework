package com.qa.testLayer.UserViewAndEdit;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;
import com.qa.pageLayer.AdminStaffPage;
import com.qa.pageLayer.DashboardPage;
import com.qa.pageLayer.EditPlayer;
import com.qa.pageLayer.LoginPage;
import com.qa.pageLayer.PlayerPage;
import com.qa.testBase.BaseClass;
import com.qa.utility.ReadExcelFile;

public class PlayerViewandEditTest extends BaseClass{

	@Test(dataProvider = "EditPlayerDataProvider")
	public void verifyAddPlayer(String firstName, String middleName, String lastName, String email, String mobile,
		 String BankName, String BranchName, String BranchNumber, String AccountNumber,
			String TransitDetails) throws InterruptedException {
		
		if (email == null || email.trim().isEmpty() || email.equalsIgnoreCase("faker")) {
		    Faker faker = new Faker();
		    email = faker.name().firstName().toLowerCase()
		            + "." + faker.name().lastName().toLowerCase()
		            + faker.number().numberBetween(100, 999)
		            + "@Yopmail.com";
		    System.out.println("✅ Generated fake email: " + email);
		}

		String licence = System.getProperty("user.dir") + "\\TestData\\Icelandic_driving_licence.jpg";
		String passport = System.getProperty("user.dir") + "\\TestData\\epassportimgpsh_fullsize_anim.jpeg";
		String NIBID = System.getProperty("user.dir") + "\\TestData\\imgpsh_fullsize_anim.png";

		LoginPage lg = new LoginPage(driver);
		lg.EnterEmailAddress("super.admin@gmail.com");
		lg.EnterPassword("Nliven@10");
		lg.clickonLogin();
		DashboardPage dp = new DashboardPage(driver);
		dp.ClickonUserSection();
		AdminStaffPage ap = new AdminStaffPage(driver);
		ap.clickOnPlayer();
		PlayerPage pp= new PlayerPage(driver);
		String excelFilePath = System.getProperty("user.dir") + "\\TestData\\TVBingoAppData.xlsx";
		String sheetName = "AddPlayer";
		String PlayerName = ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 0);
		//pp.clickonSearch();
		pp.searchPlayer(PlayerName);
		pp.ClickOnPlayerView();
		//Thread.sleep(2000);
		//driver.navigate().back(); 
		//Thread.sleep(2000);
		//pp.searchPlayer(PlayerName);
		//pp.clickonSearch();
		pp.ClickOnEdit();
		EditPlayer ep= new EditPlayer(driver);
		ep.editFirstName(firstName);
		ep.editMiddleName(middleName);
		ep.editLastName(lastName);
		ep.editEmailAddress(email);
		ep.editMobileNumber(mobile);
		ep.editIsland(2);
		
	//	ep.editDOB();
		
		ep.edituploadImage("C:\\Users\\teamnliven\\Desktop\\New folder\\Testing\\Testing\\TestData\\alexander-hipp-iEEBWgY_6lA-unsplash.jpg");
		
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
