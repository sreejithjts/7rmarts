package testscript;

import java.io.IOException;

import org.testng.annotations.Test;

import pages.AdminUsersPage;
import pages.LoginPage;
import utility.Excel_Utility;

public class AdminUsersTest extends BaseClass {
@Test(description="This test validate Whether User Is Able To Add Users")
public void validateWhetherUserIsAbleToAddUsers() throws IOException{
	String Username = Excel_Utility.getStringData(1,0,"LoginPage");
	String Password = Excel_Utility.getStringData(1,1,"LoginPage");
	LoginPage loginpage = new LoginPage(driver);
	loginpage.enterUsername(Username);
	loginpage.enterPassword(Password);
	loginpage.clickLogin();
	AdminUsersPage adminuserspage = new AdminUsersPage(driver);
	adminuserspage.adminMoreInfoClick();
	adminuserspage.newButton();
	String newUsername = Excel_Utility.getStringData(1,0,"adminuser");
	String newPassword = Excel_Utility.getStringData(1,1,"adminuser");
	adminuserspage.enterUsername(newUsername);
	adminuserspage.enterPassword(newPassword);
	adminuserspage.UserTypeFieldClick();
	adminuserspage.SubmitButton();
	
	
	
	
}

}
