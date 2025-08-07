package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.LogoutPage;
import utility.Excel_Utility;

public class LogoutTest extends BaseClass {
@Test(description = "Validate whether user is able to Logout")
public void userIsAbleToLogOut() throws IOException {
	String username = Excel_Utility.getStringData(1,0,"LoginPage");
	String password = Excel_Utility.getStringData(1,1,"LoginPage");
	LoginPage loginpage = new LoginPage(driver);
	loginpage.enterUsername(username);
	loginpage.enterPassword(password);
	loginpage.clickLogin();
	LogoutPage logoutpage = new LogoutPage(driver);
	logoutpage.clickAdminButton();
	logoutpage.clickLogoutButton();
	Boolean SignInPageDisplayed = logoutpage.isSignInButtonDisplayed();
	Assert.assertTrue(SignInPageDisplayed);
	
}
}
