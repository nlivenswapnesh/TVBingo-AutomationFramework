package com.qa.testLayer;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.pageLayer.DashboardPage;
import com.qa.pageLayer.EditReseller;
import com.qa.pageLayer.LoginPage;
import com.qa.testBase.BaseClass;
import com.qa.utility.ReadExcelFile;

public class ResellerProfileTest extends BaseClass {
	@Test(dataProvider="EditResellerDataProvider")
	public void verifyEditResellerProfile(String firstName, String middleName, String lastName, String email,
			String mobile, String business, String address1, String address2, String pincode, String address3,
			String address4, String pincode1, String contactperson, String contactmob, String contactemail,
			String secondcontactperson, String Secondcontactmob, String Secondcontactemail, String bankname,
			String brachname, String accnumber, String banknumber, String transit) throws InterruptedException {
		String excelFilePath = System.getProperty("user.dir") + "\\TestData\\TVBingoAppData.xlsx";
		String sheetName = "ResellerLogin";
		String Reselleremail = ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 0);
		String Resellerpwd = ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 1);
		String image = "C:\\Users\\HP\\Downloads\\reseller image.jpg";
		LoginPage lp = new LoginPage(driver);
		lp.EnterEmailAddress(Reselleremail);
		lp.EnterPassword(Resellerpwd);
		lp.clickonLogin();
		DashboardPage db = new DashboardPage(driver);
		db.ClickOnAccountSetting();
		db.ClickOnProfileName();
		EditReseller er = new EditReseller(driver);
		er.editFirstName(firstName);
		er.editMiddleName(middleName);
		er.editLastName(lastName);
		er.editEmailAddress(email);
		er.editMobileNumber(mobile);
		er.editIsland(1);
		er.editBusiness(business);

		er.editBusinessType(3);
		er.editBusinessCategory(1);
		er.editprofileimage(image);
		er.editAddressLine1(address1);
		er.editAddressLine2(address2);
		er.editslandforAddress(5);
		er.editPincode(pincode);

		er.addsecondAddress();
		er.addEnterAddressline1(address3);
		er.addEnterAddressLine2(address4);
		er.addSelectIslandAddress(2);
		er.addenterPinCode(pincode1);
		er.editContactPersonName(contactperson);
		er.editContactMobile(mobile);
		er.editContactEmail(contactemail);
		er.deleteAddedContactPerson();
		er.editBankName(bankname);
		er.editBranchName(brachname);
		er.editAccountNumber(accnumber);
		er.editBankNumber(banknumber);
		er.editTransitDetails(transit);
		er.clickonSaveandNext();
	}

	@DataProvider(name = "EditResellerDataProvider")
	public Object[][] EditHostDataProvider() {

		String path = System.getProperty("user.dir") + "\\TestData\\TVBingoAppData.xlsx";
		String sheet = "EditReseller";
		int rows = ReadExcelFile.getRowCount(path, sheet);
		int cols = 23;
		Object[][] data = new Object[rows - 1][cols];

		for (int i = 1; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				data[i - 1][j] = ReadExcelFile.getCellValue(path, sheet, i, j);
			}
		}
		return data;
	}
}
