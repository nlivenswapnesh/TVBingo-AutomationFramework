package com.qa.testLayer.addUsers;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;
import com.qa.pageLayer.AddAdminStaffPage;
import com.qa.pageLayer.AdminStaffPage;
import com.qa.pageLayer.DashboardPage;
import com.qa.pageLayer.LoginPage;
import com.qa.testBase.BaseClass;
import com.qa.utility.ReadExcelFile;
@Listeners(com.qa.utility.ExtentListenerClass.class)
public class AddAdminStaffTest extends BaseClass {
	@Test(dataProvider = "AddAdminDataProvider")

	public void VerifyAddAdminStaff(String firstName, String middleName, String lastName, String email, String mobile,
			String password) throws InterruptedException {
		
		if (firstName == null || firstName.trim().isEmpty() ||
			    lastName == null || lastName.trim().isEmpty()) {
			    System.out.println("⚠ Required mandatory field (firstName/lastName) is empty. Skipping test.");
			    throw new SkipException("Required test data is missing.");
			}

			// Handle email dynamically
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
		//Thread.sleep(1000);
		DashboardPage dp = new DashboardPage(driver);
		dp.ClickonUserSection();
		
		AdminStaffPage ap = new AdminStaffPage(driver);
		ap.ClickOnADD();
		AddAdminStaffPage asp = new AddAdminStaffPage(driver);
		asp.enterFirstName(firstName);
		asp.enterMiddleName(middleName);
		asp.enterLastName(lastName);
		asp.enterEmailAddress(email);
		asp.enterMobileNumber(mobile);
		asp.selectIsland(2);
		asp.enterPassword(password);
		asp.selectRole(1);
		asp.uploadImage("C:\\Users\\teamnliven\\Downloads\\alexander-hipp-iEEBWgY_6lA-unsplash.jpg");
		
		asp.uploadLicense(licence);
		//Thread.sleep(200);
		asp.ClickOnSaveandNext();
		// Thread.sleep(200);
		asp.ClickOnSaveandNext();
		
		
		asp.uploadpassport(passport);
		//Thread.sleep(200);
		asp.ClickOnSaveandNext(); 
		
		asp.uploadNIBID(NIBID);
		//Thread.sleep(200);
		asp.ClickOnSave();

		String actualMessage = asp.getSuccessMessageText();
		Assert.assertEquals(actualMessage, "Admin staff has been created successfully.",
				"Success message did not match expected text.");
	}

	@DataProvider(name = "AddAdminDataProvider")

	public String[][] AddAdminDataProvider() {
		String filename = "C:\\Users\\teamnliven\\Desktop\\New folder\\Testing\\Testing\\TestData\\TVBingoAppData.xlsx";
		String sheetName = "AddAdmin";

		int ttlRows = ReadExcelFile.getRowCount(filename, sheetName);
		int ttlColumns = ReadExcelFile.getColCount(filename, sheetName);

		// If there are no data rows (just a header), return an empty array
		if (ttlRows <= 1 || ttlColumns == 0) {
			return new String[0][0];
		}

		 String[][] data = new String[1][ttlColumns];
		    for (int j = 0; j < ttlColumns; j++) {
		        data[0][j] = ReadExcelFile.getCellValue(filename, sheetName, 1, j);
		    }
		    return data;
}
	}


