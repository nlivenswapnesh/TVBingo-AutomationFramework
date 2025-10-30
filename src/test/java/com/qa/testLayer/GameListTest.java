package com.qa.testLayer;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.pageLayer.CreateGameSetting;
import com.qa.pageLayer.DashboardPage;
import com.qa.pageLayer.EditGame;
import com.qa.pageLayer.GameList;
import com.qa.pageLayer.GameListView;
import com.qa.pageLayer.LoginPage;
import com.qa.testBase.BaseClass;
import com.qa.utility.ReadExcelFile;

public class GameListTest extends BaseClass {
	@Test(dataProvider="EditGameDataProvider")
	public void verfiyGameListTest(String Commision,String Duration,String pricecard,String megaprize,String calledduration,String titlebingo,String tagline1,String tagline2) throws InterruptedException {
		String excelFilePath = System.getProperty("user.dir") + "\\TestData\\TVBingoAppData.xlsx";
		String sheetName = "AdminLogin";
		String Adminemail = ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 0);
		String Adminpwd = ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 1);
		LoginPage lg = new LoginPage(driver);
		lg.EnterEmailAddress(Adminemail);
		lg.EnterPassword(Adminpwd);
		lg.clickonLogin();
		DashboardPage db = new DashboardPage(driver);
		db.clickOnTVBingoShow();
		GameList gl = new GameList(driver);
		//gl.searchGame();
		//gl.clickOnView();
		//Thread.sleep(2000);

		//GameListView glv = new GameListView(driver);
		//glv.viewGame();
		//driver.navigate().back();
		//gl.clickOnEdit();
		//EditGame eg= new EditGame(driver);
		//eg.EditDate("August", "12", "2025");
	    //eg.editTime("6", "20", "PM");
		//eg.editCommistionPercentage(Commision);
		//eg.editDurationOfGame(Duration);
		//eg.editPerCardPrice(pricecard);
		//eg.editPrizeMoney(megaprize);
	
	    //eg.editHiddenSequence(1);
	    //eg.editCalledNumberDuration(calledduration);
	    //eg.ClickOnSaveAndNext();
	   //CreateGameSetting cgs= new CreateGameSetting(driver);
	    //cgs.selectHostperson(4);
	    //cgs.enterTitleBingoPrize(titlebingo);
	    //cgs.enterTagLine1(tagline1);
	    //cgs.enterTagLine2(tagline2);
	    //cgs.ClickOnSave();
	    //Assert.assertTrue(cgs.verifyGameUpdateSuccessMessage(), "Game update message is missing or incorrect.");
		//gl.searchGame();
		//gl.deleteGame();
		//Assert.assertTrue(gl.verifyGamedeleteSuccessMessage(), "Game delete message is missing or incorrect.");
		Thread.sleep(2000);
		gl.clickOnFilterIcon();
		Thread.sleep(2000);
		gl.SelectfromDate("September", "8", "2025");
		Thread.sleep(2000);
		gl.SelectToDate("September", "30", "2025");
		Thread.sleep(2000);
		gl.selectStatus(2);
		gl.clickOnApplybutton();
	}

	
	@DataProvider(name = "EditGameDataProvider")

	public String[][] CreateGameDataProvider() {
	    String filename  = "C:\\Users\\teamnliven\\Desktop\\New folder\\Testing\\Testing\\TestData\\TVBingoAppData.xlsx";
	    String sheetName1 = "EditGame";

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

	}

