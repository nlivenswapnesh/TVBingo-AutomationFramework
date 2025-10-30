package com.qa.testLayer.addUsers;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;
import com.qa.pageLayer.Add;
import com.qa.pageLayer.AddPlayer;
import com.qa.pageLayer.AdminStaffPage;
import com.qa.pageLayer.DashboardPage;
import com.qa.pageLayer.LoginPage;
import com.qa.pageLayer.PlayerPage;
import com.qa.testBase.BaseClass;
import com.qa.utility.ReadExcelFile;
@Listeners(com.qa.utility.ExtentListenerClass.class)
public class AddPlayerTest extends BaseClass {

	@Test(dataProvider = "AddPlayerDataProvider")
	public void verifyAddPlayer(String firstName, String middleName, String lastName, String email, String mobile,
			String password, String BankName, String BranchName, String BranchNumber, String AccountNumber,
			String TransitDetails) throws InterruptedException {
		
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
		Thread.sleep(300);
		AdminStaffPage ap = new AdminStaffPage(driver);
		ap.clickOnPlayer();
		Thread.sleep(300);
		// ap.ClickOnADD();
		PlayerPage pp = new PlayerPage(driver);
		pp.clickOnAdd();
		Thread.sleep(300);
		AddPlayer ply = new AddPlayer(driver);
		Thread.sleep(300);
		ply.enterFirstName(firstName);
		ply.enterMiddleName(middleName);
		ply.enterLastName(lastName);
		ply.enterEmailAddress(email);
		ply.enterMobileNumber(mobile);
		ply.selectIsland(4);
		ply.enterPassword(password);
		Thread.sleep(1000);

		ply.clickonCalendar();
		//driver.findElement(By.xpath("/html/body/div/div/div/div[3]/main/div/div/div[2]/form/div[1]/div/div/div/div[10]/div/div/div/input")).sendKeys("02/02/2006");
		
		Thread.sleep(1000);
		ply.uploadImage("C:\\Users\\teamnliven\\Downloads\\alexander-hipp-iEEBWgY_6lA-unsplash.jpg");

		ply.enterBankName(BankName);
		ply.enterBranchName(BranchName);
		ply.enterBranchNumber(BranchNumber);
		ply.enterAccountNumber(AccountNumber);
		ply.enterTransitNumber(TransitDetails);
		
		//ply.uploadLicense(passport);
		ply.uploadLicense(licence);
		Thread.sleep(200);
		ply.ClickOnSaveandNext();
		Thread.sleep(200);
		ply.ClickOnSaveandNext();
	
		//ply.uploadpassport(licence);
		ply.uploadpassport(passport);
		Thread.sleep(200);
	    ply.ClickOnSaveandNext();
	//	ply.ClickOnSaveandNext();
	
		//ply.uploadNIBID(passport);
		ply.uploadNIBID(NIBID);
		Thread.sleep(200);
		//ply.ClickOnSave();
		ply.ClickOnSaveandNext();
		
		String actualMessage = ply.getSuccessMessageText();
		Assert.assertEquals(actualMessage, "Player has been added successfully.", "Success message did not match expected text.");
		Add add= new Add(driver);
		add.clickOnSalaryRange();
		add.clickOnEmploymentStatus();
		add.clickOnSourceOfIncome();
		add.clickOnprimarysource();
		add.clickOnSaveandAssign();
	}

	@DataProvider(name = "AddPlayerDataProvider")

	public String[][] AddHostDataProvider() {
		String filename = "C:\\Users\\teamnliven\\Desktop\\New folder\\Testing\\Testing\\TestData\\TVBingoAppData.xlsx";
		String sheetName = "AddPlayer";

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
