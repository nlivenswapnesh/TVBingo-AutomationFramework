package com.qa.testLayer;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.qa.pageLayer.AdminStaffPage;
import com.qa.pageLayer.AssigncardsByReseller;
import com.qa.pageLayer.DashboardPage;
import com.qa.pageLayer.LoginPage;
import com.qa.pageLayer.PlayerPage;
import com.qa.testBase.BaseClass;
import com.qa.utility.ReadExcelFile;
@Listeners(com.qa.utility.ExtentListenerClass.class)
public class AssginCardByResellerTest extends BaseClass{

	@Test(dataProvider = "AssginCardToPlayerByReseller")
	public void verifyAssignCardToPlayerByPrePaidReseller(String Cards, String refrenceId, String notes)
			throws InterruptedException {
		loginAsReseller();

		DashboardPage dp = new DashboardPage(driver);
		dp.ClickOnAssignCards();
		AssigncardsByReseller acbr= new AssigncardsByReseller(driver);
		Thread.sleep(1000);
		acbr.clickOnDropDown();
		Thread.sleep(1000);
        acbr.selectPlayer("vipin Mr player");
        acbr.selectDate("12", "September", "2025");
        acbr.enterNumberOfCards(Cards);
        acbr.clickOnPaid(1);
        acbr.selectPaymentMode(2);
        acbr.enterPaymentReferenceId(refrenceId);
        acbr.enterNotes(notes);
	
	
}
	
	
	@DataProvider(name = "AssginCardToPlayerByReseller")

	public String[][] AssginCardToPlayerByReseller() {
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
		}
		return data;
	}
	
	
	public void loginAsReseller() {
		String excelFilePath = System.getProperty("user.dir") + "\\TestData\\TVBingoAppData.xlsx";
		String sheetName = "ResellerLogin";

		String adminemail = ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 0);
		String adminpwd = ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 1);

		LoginPage lp = new LoginPage(driver);
		lp.EnterEmailAddress(adminemail);
		lp.EnterPassword(adminpwd);
		lp.clickonLogin();
	}
}