package com.qa.testLayer;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.qa.pageLayer.DashboardPage;
import com.qa.pageLayer.LoginPage;
import com.qa.testBase.BaseClass;
import com.qa.utility.ReadExcelFile;
@Listeners(com.qa.utility.ExtentListenerClass.class)

public class LoginTest extends BaseClass {
	@Test(dataProvider = "LoginDataProvider", priority = 1)

	public void verifyLoginuser(String userEmail, String usrPwd, String expectedUsername) throws Exception {

		LoginPage lg = new LoginPage(driver);
		lg.EnterEmailAddress(userEmail);

		lg.EnterPassword(usrPwd);
		lg.clickonLogin();
		DashboardPage db = new DashboardPage(driver);
		 String actualMessage = db.getSuccessMessageText();
	        Assert.assertEquals(actualMessage, "Logged in successfully.",
	            "Success message did not match expected text.");
		String actualUsername = db.getProfileName();
		Assert.assertEquals(actualUsername, expectedUsername, "Displayed username does not match expected.");
		db.ClickOnAccountSetting();
		db.ClickOnLogOut();
	}

	@DataProvider(name = "LoginDataProvider")
	public Object [][] LoginDataProvider() {
		String filename = "C:\\Users\\HP\\eclipse-workspace\\TVBingoApp\\TestData\\TVBingoAppData.xlsx";
		String sheet = "AdminLogin";
		int ttlRows = ReadExcelFile.getRowCount(filename, "AdminLogin");
		int ttlColumns = ReadExcelFile.getColCount(filename, "AdminLogin");
		int validRowCount = 0;
        for (int i = 1; i < ttlRows; i++) {
            String email = ReadExcelFile.getCellValue(filename, sheet, i, 0).trim();
            if (!email.isEmpty()) validRowCount++;
        }

        String[][] data = new String[validRowCount][ttlColumns];
        int index = 0;

        for (int i = 1; i < ttlRows; i++) {
            String email = ReadExcelFile.getCellValue(filename, sheet, i, 0).trim();
            if (email.isEmpty()) continue;

            for (int j = 0; j < ttlColumns; j++) {
                data[index][j] = ReadExcelFile.getCellValue(filename, sheet, i, j).trim();
            }
            index++;
        }

        return data;

		}
	
	

	@Test(dataProvider = "InvalidDataProvider")
	public void verifyLoginwithIncorrectCredentials(String userEmail, String usrPwd, String expectedErrorMsg) {
		try {
	        // Delay after first script execution
	        Thread.sleep(5000); // wait 5 seconds (adjust as needed)
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }
		LoginPage lg = new LoginPage(driver);
		lg.EnterEmailAddress(userEmail);
		lg.EnterPassword(usrPwd);
		lg.clickonLogin();
		String actualError = lg.getErrorMessage();
		Assert.assertEquals(actualError, expectedErrorMsg, "Error message does not match expected for invalid login.");

	}

	@DataProvider(name = "InvalidDataProvider")
	public Object [][] InvalidDataProvider() {
		String filename = "C:\\Users\\HP\\eclipse-workspace\\TVBingoApp\\TestData\\TVBingoAppData.xlsx";

		int ttlRows = ReadExcelFile.getRowCount(filename, "InvalidLoginData");
		int ttlColumns = ReadExcelFile.getColCount(filename, "InvalidLoginData");
		String data[][] = new String[ttlRows - 1][ttlColumns];

		for (int i = 1; i < ttlRows; i++)// rows =1,2
		{
			for (int j = 0; j < ttlColumns; j++)// col=0, 1,2
			{

				data[i - 1][j] = ReadExcelFile.getCellValue(filename, "InvalidLoginData", i, j);
			}

		}
		return data;
	}
}
