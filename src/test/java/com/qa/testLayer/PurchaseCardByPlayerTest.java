package com.qa.testLayer;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.pageLayer.DashboardPage;
import com.qa.pageLayer.LoginPage;
import com.qa.pageLayer.PaymentPage;
import com.qa.pageLayer.PurchaseCardsPage;
import com.qa.testBase.BaseClass;
import com.qa.utility.ReadExcelFile;

public class PurchaseCardByPlayerTest extends BaseClass {
@Test(dataProvider="PurchaseCardByPlayer")
	public void verifyPlayerPurchaseCard(String cardNumber,String expirydate,String cvc) throws InterruptedException
	{
		loginAsReseller();
		DashboardPage db= new DashboardPage(driver);
		db.clickOnPurchaseCard();
		PurchaseCardsPage pcp= new PurchaseCardsPage(driver);
		pcp.clickonCalendarIcon();
		pcp.SelectDate("August", "15", "2025");
		pcp.clickOnAddIcon();
		pcp.clickOnPurchaseCardbutton();
		PaymentPage pp= new PaymentPage(driver);
		long startTime = System.currentTimeMillis();
		Thread.sleep(1000);
		pp.enterCardNumber(cardNumber); 
		pp.enterExpiryDate(expirydate);
	Thread.sleep(1000);
		pp.enterCVCNumber(cvc);
		pp.clickOnPayNow();
		//Assert.assertTrue(pp.verifySuccessMessage(), "success message not displayed.");
		 long endTime = System.currentTimeMillis();
		    double totalTimeInSeconds = (endTime - startTime) / 1000.0;
		    System.out.println("⏱️ Total payment entry time: " + totalTimeInSeconds + " seconds");
		}

@DataProvider(name = "PurchaseCardByPlayer")

public String[][] PurchaseCardByPlayer() {
    String filename  = "C:\\Users\\HP\\eclipse-workspace\\TVBingoApp\\TestData\\TVBingoAppData.xlsx";
    String sheetName1 = "Payment";
  

    int ttlRows    = ReadExcelFile.getRowCount(filename, sheetName1);
    int ttlColumns = ReadExcelFile.getColCount(filename, sheetName1);

    // If there are no data rows (just a header), return an empty array
    if (ttlRows <= 1 || ttlColumns == 0) {
        return new String[0][0];
    }

    String[][] data = new String[ttlRows - 1][ttlColumns];
    for (int i = 1; i < ttlRows; i++) {
        for (int j = 0; j < ttlColumns; j++) {
            data[i - 1][j] = ReadExcelFile.getCellValue(
                filename, sheetName1, i, j
);
        }

    }
    return data;
        
        }
	
	public void loginAsReseller() {
        String excelFilePath = System.getProperty("user.dir") + "\\TestData\\TVBingoAppData.xlsx";
        String sheetName = "PlayerLogin";

        String playeremail = ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 0);
        String playerpwd = ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 1);

        LoginPage lp = new LoginPage(driver);
        lp.EnterEmailAddress(playeremail);                         
        lp.EnterPassword(playerpwd);
        lp.clickonLogin();
    }         
}
