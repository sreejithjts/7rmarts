package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ManageFooterTextPage;
import utility.Excel_Utility;

public class ManageFooterTextTest extends BaseClass {
@Test(description="Validate whether user is able to Manage Footer Text Page")
	public void validateuserisabletoManageFooterText() throws IOException {
		String username = Excel_Utility.getStringData(1,0,"LoginPage");
		String password = Excel_Utility.getStringData(1,1,"LoginPage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUsername(username);
		loginpage.enterPassword(password);
		loginpage.clickLogin();
		//Boolean ishomepagedisplayed=loginpage.isDashboardDisplayed();
		//Assert.assertTrue(ishomepagedisplayed);
		ManageFooterTextPage managefooter = new ManageFooterTextPage(driver);
		managefooter.moreInfo();
		managefooter.action();
		String newaddress = Excel_Utility.getStringData(1, 0, "managefooter");
		// String email=Excelutility.getStringData(1,1,"managefooter");
		managefooter.address(newaddress);
		String newemail = Excel_Utility.getStringData(1, 1, "managefooter");
		managefooter.email(newemail);
		managefooter.update();
		Boolean alertdisplayed = managefooter.isalertDisplayed();
		Assert.assertTrue(alertdisplayed);
	}

	@Test(description = "validate user is able to view the update button")
	public void validateUpdateButtonisDisplayed() throws IOException {
		String username = Excel_Utility.getStringData(1,0,"LoginPage");
		String password = Excel_Utility.getStringData(1,1,"LoginPage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUsername(username);
		loginpage.enterPassword(password);
		loginpage.clickLogin();
		//Boolean ishomepagedisplayed=loginpage.isDashboardDisplayed();
		//Assert.assertTrue(ishomepagedisplayed);
		ManageFooterTextPage managefooter = new ManageFooterTextPage(driver);
		managefooter.moreInfo();
		managefooter.action();
		Boolean buttondisplayed = managefooter.isupdatebuttonDisplayed();
		Assert.assertTrue(buttondisplayed);
	}
}
