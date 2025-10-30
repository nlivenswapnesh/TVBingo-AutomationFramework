package com.qa.testLayer;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.pageLayer.CreateGame;
import com.qa.pageLayer.CreateGameSetting;
import com.qa.pageLayer.DashboardPage;
import com.qa.pageLayer.LoginPage;
import com.qa.testBase.BaseClass;
import com.qa.utility.ReadExcelFile;

public class CreateGameTest extends BaseClass{
@Test(dataProvider="CreateGameDataProvider")
	public void VerifyCreateGame(String title,String Commision,String Duration,String pricecard,String megaprize,String calledduration,String Duration2,String titlebingo,String tagline1,String tagline2) throws InterruptedException
	{
	String excelFilePath = System.getProperty("user.dir") + "\\TestData\\TVBingoAppData.xlsx";
	String sheetName = "AdminLogin";
	String Adminemail = ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 0);
	String Adminpwd = ReadExcelFile.getCellValue(excelFilePath, sheetName, 1, 1);
	LoginPage lg = new LoginPage(driver);
	lg.EnterEmailAddress(Adminemail);
	lg.EnterPassword(Adminpwd);
	lg.clickonLogin();
	
	DashboardPage db= new DashboardPage(driver);
	db.clickOnTVBingoShow();
	db.clickOnCreateGame();
	CreateGame cg= new CreateGame(driver);
	cg.enterGameTitle(title);
	cg.clickonCalendarIcon();
	cg.selectDateAndTime30MinsAhead();
//	cg.selectNextAvailableDate();
   // cg.SelectTime("4", "15", "PM");
    cg.enterCommistionPercentage(Commision);
    cg.enterDurationOfGame(Duration);
    cg.enterPerCardPrice(pricecard);
    cg.enterPrizeMoney(megaprize);
    cg.clickOnCreateGame();
    cg.selectHiddenSequence(1);
  //  cg.automaticGamePlay();
    cg.enterCalledNumberDuration(calledduration);
    cg.ClickOnSaveAndNext();
    Thread.sleep(200);
    
    CreateGameSetting cgs= new CreateGameSetting(driver);
    cgs.selectHostperson(2);
   // cgs.enterWinnerAnnouncedDuration(Duration2);
    cgs.enterTitleBingoPrize(titlebingo);
    
    cgs.enterTagLine1(tagline1);
    cgs.enterTagLine2(tagline2);
    cgs.ClickOnSave();
    String actualMessage = cg.getSuccessMessageText();
	Assert.assertEquals(actualMessage, "Game settings updated successfully.",
			"Success message did not match expected text.");
	}

@DataProvider(name = "CreateGameDataProvider")

public String[][] CreateGameDataProvider() {
    String filename  = "C:\\Users\\teamnliven\\Desktop\\New folder\\Testing\\Testing\\TestData\\TVBingoAppData.xlsx";
    String sheetName1 = "CreateGame";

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
        System.out.println("Rows: " + (ttlRows - 1) + " Cols: " + ttlColumns);
    }
    return data;
}

}
