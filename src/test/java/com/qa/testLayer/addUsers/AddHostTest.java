package com.qa.testLayer.addUsers;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;
import com.qa.pageLayer.AddHost;
import com.qa.pageLayer.AdminStaffPage;
import com.qa.pageLayer.DashboardPage;
import com.qa.pageLayer.Hostpage;
import com.qa.pageLayer.LoginPage;
import com.qa.testBase.BaseClass;
import com.qa.utility.ReadExcelFile;
@Listeners(com.qa.utility.ExtentListenerClass.class)
public class AddHostTest extends BaseClass {

	@Test(dataProvider = "AddHostDataProvider")
	public void VerifyAddHost(String firstName,
	        String middleName,
	        String lastName,
	        String email,
	        String mobile,
	        String password,String experience,String notes,String BankName,String BranchName,String BranchNumber,String AccountNumber,String TransitDetails) 
	        		throws InterruptedException {
		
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
		

		DashboardPage dp = new DashboardPage(driver);
		dp.ClickonUserSection();
		AdminStaffPage tt  =new AdminStaffPage(driver);
	tt.clickOnHost();
		//Thread.sleep(2000);

		Hostpage hp= new Hostpage(driver);
		hp.AddHostPerson();
		AddHost ah = new AddHost(driver);
		//ah.ClickOnAddHostbtn();
		ah.enterFirstName(firstName);
		ah.enterMiddleName(middleName);
		ah.enterLastName(lastName);
		ah.enterEmailAddress(email);
		
		ah.enterMobileNumber(mobile);
		ah.selectIsland(1);
		ah.enterPassword(password);
		//Thread.sleep(2000);
		ah.selectRole(1);
	
		//Thread.sleep(2000);
		ah.uploadImage("C:\\Users\\teamnliven\\Downloads\\alexander-hipp-iEEBWgY_6lA-unsplash.jpg");
	//	Thread.sleep(3000);
		ah.SelectExperienceLevel(2);
		
		ah.enterExperienceYears("5");
		ah.SelectAvailability(1);
		ah.enternotes(notes);
		ah.enterBankName(BankName);
		ah.enterBranchName(BranchName);
		ah.enterBranchNumber(BranchNumber);
		ah.enterAccountNumber(AccountNumber);
		ah.enterTransitNumber(TransitDetails);
	
	
		ah.uploadLicense(licence);
		//Thread.sleep(1000);
		ah.ClickOnSaveandNext();
	//	Thread.sleep(200);
		ah.ClickOnSaveandNext();
	
		ah.uploadpassport(passport);
	//	Thread.sleep(1000);
		ah.ClickOnSaveandNext();
	//	Thread.sleep(200);
		ah.ClickOnSaveandNext();
	
		ah.uploadNIBID(NIBID);
		//Thread.sleep(1000);
		ah.ClickOnSave();
		String actualMessage= ah.getSuccessMessageText();
		 Assert.assertEquals(actualMessage, "Host has been created successfully.",
		         "Success message did not match expected text.");
	}
	
	
	@DataProvider(name = "AddHostDataProvider")
	public Object[][] AddHostDataProvider() {
	    String filename  = "C:\\Users\\teamnliven\\Desktop\\New folder\\Testing\\Testing\\TestData\\TVBingoAppData.xlsx";
	    String sheetName = "AddHost";

	    int ttlRows    = ReadExcelFile.getRowCount(filename, sheetName);
	    int ttlColumns = ReadExcelFile.getColCount(filename, sheetName);

	    if (ttlRows <= 1 || ttlColumns == 0) {
	        return new Object[0][0];
	    }

	    List<Object[]> validData = new ArrayList<>();

	    for (int i = 1; i < ttlRows; i++) {
	        String[] rowData = new String[ttlColumns];
	        boolean isEmptyRow = true;

	        for (int j = 0; j < ttlColumns; j++) {
	            rowData[j] = ReadExcelFile.getCellValue(filename, sheetName, i, j);
	            if (rowData[j] != null && !rowData[j].trim().isEmpty()) {
	                isEmptyRow = false;
	            }
	        }

	        if (!isEmptyRow) {
	            validData.add(rowData);
	        }
	    }

	    return validData.toArray(new Object[0][0]);
	}
	/*
	 * @DataProvider(name = "AddHostDataProvider")
	 * 
	 * public String[][] AddHostDataProvider() { String filename =
	 * "C:\\Users\\teamnliven\\Desktop\\New folder\\Testing\\Testing\\TestData\\TVBingoAppData.xlsx"
	 * ; String sheetName = "AddHost";
	 * 
	 * int ttlRows = ReadExcelFile.getRowCount(filename, sheetName); int ttlColumns
	 * = ReadExcelFile.getColCount(filename, sheetName);
	 * 
	 * // If there are no data rows (just a header), return an empty array if
	 * (ttlRows <= 1 || ttlColumns == 0) { return new String[0][0]; }
	 * 
	 * String[][] data = new String[ttlRows - 1][ttlColumns]; for (int i = 1; i <
	 * ttlRows; i++) { for (int j = 0; j < ttlColumns; j++) { data[i - 1][j] =
	 * ReadExcelFile.getCellValue( filename, sheetName, i, j ); } } return data; }
	 */
}


