package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import utility.Excel_Utility;

public class LoginTest extends BaseClass{
	
@Test(retryAnalyzer=retry.Retry.class)
public void verifyUserIsAbleToLoginWithValidCredentials() throws IOException
{
	//String username = "admin";
	//String password = "admin";
	String username = Excel_Utility.getStringData(1,0,"LoginPage");
	String password = Excel_Utility.getStringData(1,1,"LoginPage");
	LoginPage loginpage = new LoginPage(driver);
	loginpage.enterUsername(username);
	loginpage.enterPassword(password);
	loginpage.clickLogin();
	Boolean ishomepagedisplayed=loginpage.isDashboardDisplayed();
	Assert.assertTrue(ishomepagedisplayed);
}
@Test(description="This test validate whether user is able to login with Invalid Username and Valid Password")
public void verifyUserIsNotAbleToLoginWithInvalidUsernameAndValidPassword() throws IOException
{
	//String username = "Test";
	//String password = "admin";
	String username = Excel_Utility.getStringData(2,0,"LoginPage");
	String password = Excel_Utility.getStringData(2,1,"LoginPage");
	LoginPage loginpage = new LoginPage(driver);
	loginpage.enterUsername(username);
	loginpage.enterPassword(password);
	loginpage.clickLogin();
	Boolean isalertdisplayed=loginpage.isAlertDisplayed();
	Assert.assertTrue(isalertdisplayed);
}
@Test(description="This test validate whether user is able to login with Valid Username and Invalid Password")
public void verifyUserIsNotAbleToLoginWithvalidUsernameAndInValidPassword() throws IOException
{
	//String username = "admin";
	//String password = "Test";
	String username = Excel_Utility.getStringData(3,0,"LoginPage");
	String password = Excel_Utility.getStringData(3,1,"LoginPage");
	LoginPage loginpage = new LoginPage(driver);
	loginpage.enterUsername(username);
	loginpage.enterPassword(password);
	loginpage.clickLogin();
	Boolean isalertdisplayed=loginpage.isAlertDisplayed();
	Assert.assertTrue(isalertdisplayed);
}
@Test(description="Verify whether user is able to login with Invalid Username and Invalid Password")
public void verifyUserIsNotAbleToLoginWithInvalidUsernameAndInValidPassword() throws IOException
{
	//String username = "Test";
	//String password = "Test";
	String username = Excel_Utility.getStringData(4,0,"LoginPage");
	String password = Excel_Utility.getStringData(4,1,"LoginPage");
	LoginPage loginpage = new LoginPage(driver);
	loginpage.enterUsername(username);
	loginpage.enterPassword(password);
	loginpage.clickLogin();
	Boolean isalertdisplayed=loginpage.isAlertDisplayed();
	Assert.assertTrue(isalertdisplayed);
}
}

