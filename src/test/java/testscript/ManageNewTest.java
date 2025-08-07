package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ManageNewsPage;
import utility.Excel_Utility;

public class ManageNewTest extends BaseClass {
@Test(description = "Validate whether user is able to Manange News Entry")
public void manageNewsEntry() throws IOException {
	    
	String username = Excel_Utility.getStringData(1,0,"LoginPage");
	String password = Excel_Utility.getStringData(1,1,"LoginPage");
	LoginPage loginpage = new LoginPage(driver);
	loginpage.enterUsername(username);
	loginpage.enterPassword(password);
	loginpage.clickLogin();
	//Boolean ishomepagedisplayed=loginpage.isDashboardDisplayed();
	//Assert.assertTrue(ishomepagedisplayed);   
        ManageNewsPage manageNewsPage = new ManageNewsPage(driver);
        manageNewsPage.clickManageNewsLink();
        //Assert.assertTrue(manageNewsPage.isManageNewsPageVisible());
        //manageNewsPage.clickNewButton();
        String newsContent = Excel_Utility.getStringData(1,0,"ManageNews");
        manageNewsPage.enterNewsText(newsContent);
        manageNewsPage.clickSaveButton();
        Boolean alert=manageNewsPage.isSuccessAlertDisplayed();
        Assert.assertTrue(alert);
    }
}
