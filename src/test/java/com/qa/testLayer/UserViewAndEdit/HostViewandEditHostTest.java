package com.qa.testLayer.UserViewAndEdit;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;
import com.qa.pageLayer.AddHost;
import com.qa.pageLayer.AdminStaffPage;
import com.qa.pageLayer.DashboardPage;
import com.qa.pageLayer.EditAdmin;
import com.qa.pageLayer.EditHost;
import com.qa.pageLayer.Hostpage;
import com.qa.pageLayer.LoginPage;
import com.qa.testBase.BaseClass;
import com.qa.utility.ReadExcelFile;
@Listeners(com.qa.utility.ExtentListenerClass.class)
public class HostViewandEditHostTest extends BaseClass {

	@Test(dataProvider = "EditHostDataProvider")
	public void verifyViewandEditHost(String firstName, String middleName, String lastName, String email, String mobile,
			String experience, String notes, String BankName, String BranchName, String BranchNumber,
			String AccountNumber, String TransitDetails) throws InterruptedException {
		
		
		if (email == null || email.trim().isEmpty() || email.equalsIgnoreCase("faker")) {
		    Faker faker = new Faker();
		    email = faker.name().firstName().toLowerCase()
		            + "." + faker.name().lastName().toLowerCase()
		            + faker.number().numberBetween(100, 999)
		            + "@Yopmail.com";
		    System.out.println("✅ Generated fake email: " + email);
		}
		LoginPage lp = new LoginPage(driver);
		lp.EnterEmailAddress("super.admin@gmail.com");
		lp.EnterPassword("Nliven@10");
		lp.clickonLogin();
		DashboardPage dp = new DashboardPage(driver);
		dp.ClickonUserSection();
		//Thread.sleep(2000);
		AdminStaffPage asp = new AdminStaffPage(driver);
		asp.clickOnHost();
		Hostpage hp = new Hostpage(driver);

		String excelFilePath = "C:\\Users\\teamnliven\\Desktop\\New folder\\Testing\\Testing\\TestData\\TVBingoAppData.xlsx";
		String sheetName = "AddHost";
		String hostName = ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 0);
		String licence = System.getProperty("user.dir") + "\\TestData\\Icelandic_driving_licence.jpg";
		String passport = System.getProperty("user.dir") + "\\TestData\\epassportimgpsh_fullsize_anim.jpeg";
		String NIBID = System.getProperty("user.dir") + "\\TestData\\imgpsh_fullsize_anim.png";
		//Thread.sleep(1000);
		//hp.ClickOnsearchBox();
		hp.SearchandEneter(hostName);
		//Thread.sleep(2000);
		//hp.ClickOnHostView();

	//	Thread.sleep(2000);
		
		//driver.navigate().back();
	//	Thread.sleep(2000);

		//hp.SearchandEneter(hostName);
	//	Thread.sleep(2000);
	//	hp.ClickOnEdit();
		EditHost eh = new EditHost(driver);
         eh.ClickOnEdit();
		eh.editFirstName(firstName);
		eh.editMiddleName(middleName);
		eh.editLastName(lastName);
		eh.editEmailAddress(email);
		eh.editMobileNumber(mobile);
		eh.editIsland(2);
		eh.editRole(2);
		eh.edituploadImage("C:\\Users\\teamnliven\\Downloads\\alexander-hipp-iEEBWgY_6lA-unsplash.jpg");
	//	eh.edituploadImage("C:\\Users\\teamnliven\\Downloads\\alexander-hipp-iEEBWgY_6lA-unsplash.jpg");
		eh.editExperienceLevel(0);

		eh.editExperienceYear(experience);
		eh.editAvailability(2);
		eh.editnotes(notes);
		eh.editBankName(BankName);
		eh.editBranchName(BranchName);
		eh.editBranchNumber(BranchNumber);
		
		eh.editAccountNumber(AccountNumber);
		eh.editTransitNumber(TransitDetails);
		
		
		
		/*
		 * //Thread.sleep(200); //eh.
		 * edituploadLicense("C:\\Users\\teamnliven\\Desktop\\New folder\\Testing\\Testing\\TestData\\epassportimgpsh_fullsize_anim.jpeg"
		 * ); //eh.edituploadLicense(passport); eh.edituploadLicense(licence);
		 * 
		 * //eh.
		 * edituploadLicense("C:\\Users\\teamnliven\\Desktop\\New folder\\Testing\\Testing\\TestData\\Icelandic_driving_licence.jpg"
		 * ); Thread.sleep(200); eh.ClickOnSaveandNext();
		 * eh.edituploadpassport(licence); // eh.
		 * edituploadpassport("C:\\Users\\teamnliven\\Desktop\\New folder\\Testing\\Testing\\TestData\\epassportimgpsh_fullsize_anim.jpeg"
		 * ); Thread.sleep(200); eh.ClickOnSaveandNext();
		 * eh.edituploadpassport(passport); // eh.
		 * edituploadNIBID("C:\\Users\\teamnliven\\Desktop\\New folder\\Testing\\Testing\\TestData\\imgpsh_fullsize_anim.png"
		 * ); eh.edituploadNIBID(passport); eh.edituploadNIBID(NIBID);
		 */

		eh.ClickOnSave();
		String actualMessage = eh.getSuccessMessageText();
		Assert.assertEquals(actualMessage, "Host has been updated successfully.",
				"Success message did not match expected text.");
		asp.ClickOnSearchBox();
		asp.SearchandEneter(firstName);
		asp.ClickOnViewIconForAdmin();
	}

	@DataProvider(name = "EditHostDataProvider")
	public Object[][] EditHostDataProvider() {

		String path = "C:\\Users\\teamnliven\\Desktop\\New folder\\Testing\\Testing\\TestData\\TVBingoAppData.xlsx";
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
