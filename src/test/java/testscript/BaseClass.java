package testscript;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass {
	public WebDriver driver;// driver declared globally webdriver is interface,driver is reference variable
	
@BeforeMethod(alwaysRun=true)
public void browserInitialization()
{
	
	
driver= new ChromeDriver(); //initialize browser . 
driver.get("https://groceryapp.uniqassosiates.com/admin/login");
driver.manage().window().maximize();
//driver.close();
}
@AfterMethod(alwaysRun=true)
public void driverQuit()
{
	driver.quit();
	//driver.close();

}}
