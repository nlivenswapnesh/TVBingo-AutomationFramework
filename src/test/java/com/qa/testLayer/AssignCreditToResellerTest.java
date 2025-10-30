package com.qa.testLayer;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.pageLayer.AdminStaffPage;
import com.qa.pageLayer.AssignCreditToReseller;
import com.qa.pageLayer.AssigncardsByReseller;
import com.qa.pageLayer.CreditsPage;
import com.qa.pageLayer.DashboardPage;
import com.qa.pageLayer.LoginPage;
import com.qa.pageLayer.ResellerPage;
import com.qa.testBase.BaseClass;
import com.qa.utility.ReadExcelFile;

public class AssignCreditToResellerTest extends BaseClass{
	@Test(dataProvider="AssignCreditToResellerByAdmin",priority = 2,enabled = true)
	public void verfiyAssignCreditToReseller(String ResellerName,String amount,String commisionpercentage,String refrence,String note) throws InterruptedException
	{
		String excelFilePath = System.getProperty("user.dir") + "\\TestData\\TVBingoAppData.xlsx";
		String sheetName = "AdminLogin";
		String adminemail = ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 0);
		String adminpwd= ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 1);
		
		LoginPage lp = new LoginPage(driver);
		lp.EnterEmailAddress(adminemail);
		lp.EnterPassword(adminpwd);
		lp.clickonLogin();
		DashboardPage db= new DashboardPage(driver);
		db.ClickonUserSection();
		AdminStaffPage asp= new AdminStaffPage(driver);
		asp.clickOnReseller();
		Thread.sleep(1000);		
		ResellerPage rp= new ResellerPage(driver);
		rp.clickOnSearch();
		rp.enterResellerName(ResellerName);
		Thread.sleep(1000);
		rp.clickOnAssignCredit();
		AssignCreditToReseller acr= new AssignCreditToReseller(driver);
		acr.enterAmount(amount);
		acr.enterCommission(commisionpercentage);
		
		
		acr.selectPaymentMode(2);
		acr.enterPaymentRefrenceId(refrence);
		acr.enterNote(note);
		acr.ClickOnAssign();
		Assert.assertTrue(acr.verifyCreditAssignSuccessMessage(), "Credit assignment success message not displayed.");
	}

	

	@Test(dataProvider="AssignCreditToResellerByAdmin",priority = 1,enabled=false)
	public void verfiyAssignCreditToResellerByResellerCredit(String ResellerName,String amount,String commisionpercentage,String refrence,String note) throws InterruptedException
	{
		loginAsAdmin();
		DashboardPage db= new DashboardPage(driver);
		db.ClickonUserSection();
		AdminStaffPage asp= new AdminStaffPage(driver);
		asp.clickOnResellerCredit();
		Thread.sleep(2000);
		CreditsPage cp= new CreditsPage(driver);
		cp.clickOnAddIcon();
		AssignCreditToReseller acr= new AssignCreditToReseller(driver);
		acr.selectReseller(2);
		acr.enterAmount(amount);
		acr.enterCommission(commisionpercentage);
		Thread.sleep(2000);
		acr.selectPaidoption(1);
		if (acr.isPaymentModeVisible()) {
		    acr.selectPaymentMode(2); // ← argument passed only when safe
		} else {
		    System.out.println("Payment Mode is hidden, skipping selection.");
		}
		
		if (acr.isPaymentReferenceVisible()) {
		    acr.enterPaymentRefrenceId(refrence); // ← safe to pass string
		} else {
		    System.out.println("Payment Reference is hidden, skipping entry.");
		}
		acr.enterNote(note);
		acr.ClickOnAssign();
		Assert.assertTrue(acr.verifyCreditAssignSuccessMessage(), "Credit assignment success message not displayed.");
		
	}
	@DataProvider(name = "AssignCreditToResellerByAdmin")

	public String[][] AssignCreditToResellerByAdmintwo() {
	    String filename  = "C:\\Users\\teamnliven\\Desktop\\New folder\\Testing\\Testing\\TestData\\TVBingoAppData.xlsx";
	    String sheetName1 = "AssignCreditByAdmin";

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

