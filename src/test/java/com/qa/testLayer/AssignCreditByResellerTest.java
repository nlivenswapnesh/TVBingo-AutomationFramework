package com.qa.testLayer;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.qa.pageLayer.AssignCreditByReseller;
import com.qa.pageLayer.AssigncardsByReseller;
import com.qa.pageLayer.DashboardPage;
import com.qa.pageLayer.LoginPage;
import com.qa.pageLayer.PaymentPage;
import com.qa.testBase.BaseClass;
import com.qa.utility.ReadExcelFile;
@Listeners(com.qa.utility.ExtentListenerClass.class)
public class AssignCreditByResellerTest extends BaseClass{

	@Test(dataProvider="AssignCreditByReseller",priority = 1)
	
	public void verfiyAssignCreditByReseller(String amount,String refrence,String note,String cardNumber,String expirydate,String cvc) throws InterruptedException
	{
		loginAsReseller();
		DashboardPage db= new DashboardPage(driver);
		
		db.clickOnAssignCredit();
		AssigncardsByReseller acbr= new AssigncardsByReseller(driver);
		acbr.clickOnBuyMoreCredit();
		Thread.sleep(200);
		AssignCreditByReseller tty= new AssignCreditByReseller(driver);
		tty.enterAmount(amount);
		tty.selectPaymentMode();
		tty.enterNote(note);
		tty.clickOnSave();
		Assert.assertTrue(tty.verifySuccessMessage(), "success message not displayed.");
		
		PaymentPage pp= new PaymentPage(driver);
		long startTime = System.currentTimeMillis();
		pp.enterCardNumber(cardNumber); 
		pp.enterExpiryDate(expirydate);
	    Thread.sleep(100);
		pp.enterCVCNumber(cvc);
		pp.clickOnPayNow();
		String actualMessage = pp.verifySuccessMessage();
		Assert.assertEquals(actualMessage, "Thank You! Your Payment Was Successful",
				"Success message did not match expected text.");
		
		//Assert.assertTrue(pp.verifySuccessMessage(), "success message not displayed.");
		 long endTime = System.currentTimeMillis();
		    double totalTimeInSeconds = (endTime - startTime) / 1000.0;
		    System.out.println("⏱️ Total payment entry time: " + totalTimeInSeconds + " seconds");
		 
		}
	
	

		@DataProvider(name = "AssignCreditByReseller")

		public String[][] AssignCreditByReseller() {
		    String filename  = "C:\\Users\\teamnliven\\Desktop\\New folder\\Testing\\Testing\\TestData\\TVBingoAppData.xlsx";
		    String sheetName1 = "AssginCreditByReseller";
		  

		    int ttlRows    = ReadExcelFile.getRowCount(filename, sheetName1);
		    int ttlColumns = ReadExcelFile.getColCount(filename, sheetName1);

		    // If there are no data rows (just a header), return an empty array
		    if (ttlRows <= 1 || ttlColumns == 0) {
		        return new String[0][0];
		    }
		    int totalTestCases = ttlRows - 1; // excluding header
		    System.out.println(" Total test cases to be executed: " + totalTestCases);

		    String[][] data = new String[1][ttlColumns];
		    for (int j = 0; j < ttlColumns; j++) {
		        data[0][j] = ReadExcelFile.getCellValue(filename, sheetName1, 1, j);
		    }
		    return data;
}
		
		public void loginAsReseller() {
	        String excelFilePath = System.getProperty("user.dir") + "\\TestData\\TVBingoAppData.xlsx";
	        String sheetName = "ResellerLogin";

	        String reselleremail = ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 0);
	        String resellerpwd = ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 1);

	        LoginPage lp = new LoginPage(driver);
	        lp.EnterEmailAddress(reselleremail);                         
	        lp.EnterPassword(resellerpwd);
	        lp.clickonLogin();
	    }         
	
	
}
