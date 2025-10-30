package com.qa.testLayer.UserViewAndEdit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.qa.pageLayer.AdminStaffPage;
import com.qa.pageLayer.DashboardPage;
import com.qa.pageLayer.EditAdmin;
import com.qa.pageLayer.LoginPage;
import com.qa.testBase.BaseClass;
import com.qa.utility.ReadExcelFile;
@Listeners(com.qa.utility.ExtentListenerClass.class)
public class AdminViewandEditTest extends BaseClass {
	@Test(dataProvider = "EditDataProvider")
	public void verifyViewAdmin(String firstName, String middleName, String lastName, String email, String mobile)
			throws InterruptedException {
		LoginPage lp = new LoginPage(driver);
		lp.EnterEmailAddress("super.admin@gmail.com");
		lp.EnterPassword("Nliven@10");
		lp.clickonLogin();
		DashboardPage dp = new DashboardPage(driver);
		dp.ClickonUserSection();
		Thread.sleep(2000);
		AdminStaffPage asp = new AdminStaffPage(driver);

		String excelFilePath = System.getProperty("user.dir") + "\\TestData\\TVBingoAppData.xlsx";
		String sheetName = "AddAdmin";
		String adminName = ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 0);
		asp.ClickOnSearchBox();
		asp.SearchandEneter(adminName);
		Thread.sleep(2000);
		asp.ClickOnViewIconForAdmin();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement Identification = driver.findElement(By.xpath("//div[contains(text(),'Identification Details')]"));
		js.executeScript("arguments[0].scrollIntoView(true);", Identification);
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(2000);

		asp.SearchandEneter(adminName);
		Thread.sleep(2000);
		asp.ClickOnEdit();
		EditAdmin ea = new EditAdmin(driver);

		ea.editFirstName(firstName);
		ea.editMiddleName(middleName);
		ea.editLastName(lastName);
		ea.editEmailAddress(email);
		ea.editMobileNumber(mobile);
		ea.editIsland("New Providence");
		Thread.sleep(2000);
		ea.edituploadImage("C:\\Users\\teamnliven\\Downloads\\alexander-hipp-iEEBWgY_6lA-unsplash.jpg");
		ea.ClickOnSave();
		String actualMessage= ea.getSuccessMessageText();
		 Assert.assertEquals(actualMessage, "Admin staff has been updated successfully.",
		         "Success message did not match expected text.");	
		 asp.ClickOnSearchBox();
		 asp.SearchandEneter(firstName);
		 asp.ClickOnViewIconForAdmin();
	}

	@DataProvider(name = "EditDataProvider")
	public Object[][] EditDataProvider() {
		String path = System.getProperty("user.dir") + "\\TestData\\TVBingoAppData.xlsx";
		String sheet = "EditAdmin";
		int rows = ReadExcelFile.getRowCount(path, sheet);

		Object[][] data = new Object[rows - 1][5]; // 5 columns expected

		for (int i = 1; i < rows; i++) {
			for (int j = 0; j < 5; j++) {
				data[i - 1][j] = ReadExcelFile.getCellValue(path, sheet, i, j);
			}
		}
		return data;
	}

}
