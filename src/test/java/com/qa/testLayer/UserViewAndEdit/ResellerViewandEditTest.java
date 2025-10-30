package com.qa.testLayer.UserViewAndEdit;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.pageLayer.AdminStaffPage;
import com.qa.pageLayer.DashboardPage;
import com.qa.pageLayer.EditReseller;
import com.qa.pageLayer.LoginPage;
import com.qa.pageLayer.ResellerPage;
import com.qa.testBase.BaseClass;
import com.qa.utility.ReadExcelFile;

public class ResellerViewandEditTest extends BaseClass {

	@Test(dataProvider="EditResellerDataProvider")
	public void Verifyresellerviewandedit(String firstName, String middleName, String lastName, String email,
			String mobile, String business,String address1, String address2, String pincode,String address3, String address4, String pincode1,String contactperson,
			String contactmob, String contactemail,String secondcontactperson, String Secondcontactmob,
			String Secondcontactemail, String bankname, String brachname, String accnumber, String banknumber,
			String transit) throws InterruptedException {
		LoginPage lp = new LoginPage(driver);
		lp.EnterEmailAddress("super.admin@gmail.com");
		lp.EnterPassword("Nliven@10");
		lp.clickonLogin();
		DashboardPage dp = new DashboardPage(driver);
		dp.ClickonUserSection();
		AdminStaffPage ap = new AdminStaffPage(driver);
		ap.clickOnReseller();
		ResellerPage rp = new ResellerPage(driver);
		String excelFilePath = System.getProperty("user.dir") + "\\TestData\\TVBingoAppData.xlsx";
		String sheetName = "AddReseller";
		String resellerName = ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 0);
		String image="C:\\Users\\teamnliven\\Desktop\\New folder\\Testing\\Testing\\TestData\\alexander-hipp-iEEBWgY_6lA-unsplash.jpg";
		String licence = System.getProperty("user.dir") + "\\TestData\\Icelandic_driving_licence.jpg";
		String passport = System.getProperty("user.dir") + "\\TestData\\epassportimgpsh_fullsize_anim.jpeg";
		String NIBID = System.getProperty("user.dir") + "\\TestData\\imgpsh_fullsize_anim.png";
		rp.clickOnSearch();
		rp.enterResellerName(resellerName);
		rp.ClickOnResellerView();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//li[@class=\"MuiBreadcrumbs-li\"])[4]")));
		Thread.sleep(1000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement ContactInformation = driver
				.findElement(By.xpath("(//h5[@class=\"MuiTypography-root MuiTypography-h5 css-elr2b6\"])[3]"));
		js.executeScript("arguments[0].scrollIntoView(true);", ContactInformation);
		Thread.sleep(2000);
		WebElement Identification = driver.findElement(By.xpath("//div[contains(text(),'Identification Details')]"));
		js.executeScript("arguments[0].scrollIntoView(true);", Identification);
		Thread.sleep(2000);
		WebElement BussinessDetails = driver.findElement(By.xpath("//div[contains(text(),'Business Details')]"));
		js.executeScript("arguments[0].scrollIntoView(true);", BussinessDetails);
		Thread.sleep(2000);
		driver.navigate().back();
		rp.enterResellerName(resellerName);
		Thread.sleep(1000);

		rp.ClickOnEdit();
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
