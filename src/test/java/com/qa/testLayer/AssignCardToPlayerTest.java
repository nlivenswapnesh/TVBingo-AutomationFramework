package com.qa.testLayer;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.pageLayer.AdminStaffPage;
import com.qa.pageLayer.AssignCardToPlayer;
import com.qa.pageLayer.DashboardPage;
import com.qa.pageLayer.LoginPage;
import com.qa.pageLayer.PlayerPage;
import com.qa.testBase.BaseClass;
import com.qa.utility.ReadExcelFile;

public class AssignCardToPlayerTest extends BaseClass {
	@Test(dataProvider = "AssginCardToPlayerByAdmin")
	public void verifyAssignCardToPlayerByAdmin(String Cards, String refrenceId, String notes)
			throws InterruptedException {
		loginAsAdmin();

		DashboardPage dp = new DashboardPage(driver);
		dp.ClickonUserSection();
		AdminStaffPage asp = new AdminStaffPage(driver);
		asp.clickOnPlayer();
		PlayerPage pp = new PlayerPage(driver);
		String excelFilePath1 = System.getProperty("user.dir") + "\\TestData\\TVBingoAppData.xlsx";
		String sheetName1 = "AddPlayer";
		String PlayerName = ReadExcelFile.getCellValue(excelFilePath1, sheetName1, 1, 0);
	//	pp.clickonSearch();
		Thread.sleep(1000);
		pp.searchPlayer(PlayerName);
		Thread.sleep(2000);
		pp.ClickOnAssignCard();
		AssignCardToPlayer acp = new AssignCardToPlayer(driver);
		acp.clickOnCalendar();
		acp.SelectDate();
		acp.enterNumberOfCards(Cards);
		acp.clickONPaid();
		acp.SelectPaymentMode(1);

		acp.enterPayemetRefrenceId(refrenceId);
		acp.enterNotes(notes);
		acp.clickOnSave();

	}

	@DataProvider(name = "AssginCardToPlayerByAdmin")

	public String[][] AssginCardToPlayer() {
		String filename = "C:\\Users\\teamnliven\\Desktop\\New folder\\Testing\\Testing\\TestData\\TVBingoAppData.xlsx";
		String sheetName1 = "AssignCardToplayerByReseller";

		int ttlRows = ReadExcelFile.getRowCount(filename, sheetName1);
		int ttlColumns = ReadExcelFile.getColCount(filename, sheetName1);

		// If there are no data rows (just a header), return an empty array
		if (ttlRows <= 1 || ttlColumns == 0) {
			return new String[0][0];
		}

		String[][] data = new String[ttlRows - 1][ttlColumns];
		for (int i = 1; i < ttlRows; i++) {
			for (int j = 0; j < ttlColumns; j++) {
				data[i - 1][j] = ReadExcelFile.getCellValue(filename, sheetName1, i, j);
			}
			System.out.println("Rows fetched: " + data.length);

		}
		return data;
	}

	public void loginAsAdmin() {
		String excelFilePath = System.getProperty("user.dir") + "\\TestData\\TVBingoAppData.xlsx";
		String sheetName = "AdminLogin";

		String adminemail = ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 0);
		String adminpwd = ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 1);

		LoginPage lp = new LoginPage(driver);
		lp.EnterEmailAddress(adminemail);
		lp.EnterPassword(adminpwd);
		lp.clickonLogin();
	}

}
