package com.qa.testLayer.addUsers;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;
import com.qa.pageLayer.AddReseller;
import com.qa.pageLayer.AdminStaffPage;
import com.qa.pageLayer.BusinessKYCVerification;
import com.qa.pageLayer.DashboardPage;
import com.qa.pageLayer.KYCVerification;
import com.qa.pageLayer.LoginPage;
import com.qa.pageLayer.ResellerPage;
import com.qa.testBase.BaseClass;
import com.qa.utility.ReadExcelFile;
@Listeners(com.qa.utility.ExtentListenerClass.class)
public class AddResellerTest extends BaseClass {
	@Test(dataProvider = "AddResellerDataProvider")
	public void VerifyAddReseller(String firstName, String middleName, String lastName, String email, String mobile,
			String business, String password, String address1, String address2, String pincode, String contactperson,
			String contactmob, String contactemail, String secondcontactperson, String Secondcontactmob,
			String Secondcontactemail, String bankname, String brachname, String accnumber, String banknumber,
			String transit) throws InterruptedException {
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
		String image = "C:\\Users\\teamnliven\\Downloads\\alexander-hipp-iEEBWgY_6lA-unsplash.jpg";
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
		ap.clickOnReseller();
		ResellerPage rp = new ResellerPage(driver);
		rp.clickOnAdd();
		AddReseller ar = new AddReseller(driver);
		ar.enterFirstName(firstName);
		ar.enterMiddleName(middleName);
		ar.enterLastName(lastName);
		ar.enterEmailAddress(email);
		ar.enterMobileNumber(mobile);
		ar.selectIsland(2);
		ar.enterBusiness(business);
		ar.selectBusinessType(2);
		ar.selectBusinessCategory(2);
		ar.selectResellerType(2);

		ar.enterPassword(password);
		ar.selectUserRole(1);

		ar.uploadprofileimage(image);
		ar.enterAddressLine1(address1);
		ar.enterAddressLine2(address2);
		ar.selectIslandforAddress(3);
		ar.enterPincode(pincode);
		ar.addsecondAddress();
		ar.addEnterAddressline1(address1);
		ar.addEnterAddressLine2(address2);
		ar.addSelectIslandAddress(4);
		ar.addenterPinCode(pincode);
		ar.deleteAddress();

		ar.enterContactPersonName(contactperson);
		ar.enterContactMobile(contactmob);
		ar.enterContactEmail(contactemail);
		ar.AddSecondContactPerson();
		ar.enterSecondContactPerson(secondcontactperson);
		ar.enterSecondContactPersonMobile(Secondcontactmob);
		ar.enterSecondContactPersonEmail(Secondcontactemail);
		ar.enterBankName(bankname);
		ar.enterBranchName(brachname);
		ar.enterAccountNumber(accnumber);
		ar.enterBankNumber(banknumber);
		ar.enterTransitDetails(transit);
		ar.clickonSaveandNext();
		String actualMessage = ar.getSuccessMessageText();
		Assert.assertEquals(actualMessage, "Reseller has been added successfully.",
				"Success message did not match expected text.");
        Thread.sleep(1000);
		KYCVerification kyc = new KYCVerification(driver);

		kyc.uploadLicense(licence);
Thread.sleep(2000);
		kyc.ClickOnSaveandNext();

		kyc.uploadpassport(passport);
		Thread.sleep(2000);

		kyc.ClickOnSaveandNext();
		Thread.sleep(2000);

		kyc.uploadNIBID(NIBID);

		kyc.ClickOnSaveandNext();
		Thread.sleep(2000);
		BusinessKYCVerification bkyc= new BusinessKYCVerification(driver);
		bkyc.uploadBusinessLisense(licence);
		bkyc.ClickOnSaveandNext();
		bkyc.uploadNationalInsuranceBoardRegistration(licence);
		bkyc.ClickOnSaveandNext();
		bkyc.uploadOrganisationRegistrationDocument(licence);
		bkyc.ClickOnSave();
		
	}

	@DataProvider(name = "AddResellerDataProvider")

	public String[][] AddResellerDataProvider() {
		String filename = "C:\\Users\\teamnliven\\Desktop\\New folder\\Testing\\Testing\\TestData\\TVBingoAppData.xlsx";
		String sheetName = "AddReseller";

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
//		String[][] data = new String[ttlRows - 1][ttlColumns];
//		for (int i = 1; i < ttlRows; i++) {
//			for (int j = 0; j < ttlColumns; j++) {
//				data[i - 1][j] = ReadExcelFile.getCellValue(filename, sheetName, i, j);
//			}
//		}
//		return data;
//
//	}
}
