package testscript;

import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ManageContactPage;
import utility.Excel_Utility;

public class ManageContactTest extends BaseClass {
@Test(description="Validate whether user is able to Manage Contact Page")
public void validateUserIsAbleToManageContactTestPage() throws IOException {
	String Username = Excel_Utility.getStringData(1,0,"Loginpage");
	String Password = Excel_Utility.getStringData(1,1,"Loginpage");
	LoginPage loginpage = new LoginPage(driver);
	loginpage.enterUsername(Username);
	loginpage.enterPassword(Password);
	loginpage.clickLogin();
	ManageContactPage managecontact = new ManageContactPage(driver);
	managecontact.moreinfo();
	managecontact.Action();
	String newPhoneNumber = Excel_Utility.getIntegerData(1,0,"ManageContact");
	managecontact.Phone(newPhoneNumber);
	String newEmail = Excel_Utility.getStringData(1,1,"ManageContact");
	managecontact.Email(newEmail);
	String newAddress = Excel_Utility.getStringData(1,2,"ManageContact");
	managecontact.Adress(newAddress);
	String newDeliveryTime = Excel_Utility.getIntegerData(1,3,"ManageContact");
	managecontact.DeliveryTime(newDeliveryTime);
	String newDeliveryCharge = Excel_Utility.getIntegerData(1,4,"ManageContact");
	managecontact.DeliveryChargeLimit(newDeliveryCharge);
	JavascriptExecutor js = (JavascriptExecutor)driver;
	js.executeScript("window.scrollBy(0,document.body.scrollHeight)","");
	managecontact.Update();
	Boolean alertdisplayed = managecontact.isAlertDisplayed();
	Assert.assertTrue(alertdisplayed);
			}

}
