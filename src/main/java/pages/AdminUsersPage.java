package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AdminUsersPage {
@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-admin' and @class='nav-link']") WebElement AdminMoreInfo;
@FindBy(xpath="//a[@class='btn btn-rounded btn-danger']") WebElement NewButton;
@FindBy(xpath="//input[@name='username']") WebElement UsernameField;
@FindBy(xpath="//input[@type='password']") WebElement PasswordField;
@FindBy(xpath="//select[@id='user_type']") WebElement UserTypeField;
@FindBy(xpath="//button[@type='submit' and @name='Create']")WebElement SubmitButton;

public WebDriver driver;
public WebDriverWait wait;
public AdminUsersPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);	
	wait=new WebDriverWait(driver,Duration.ofSeconds(10));
}
public void adminMoreInfoClick() {
	AdminMoreInfo.click();
}
public void newButton() {
	NewButton.click();
}
public void enterUsername(String newUsername) {
	UsernameField.sendKeys(newUsername);
}
public void enterPassword(String newPassword) {
	PasswordField.sendKeys(newPassword);
}
public void UserTypeFieldClick() {
	Select select = new Select(UserTypeField);
	select.selectByVisibleText("Staff");
}
public void SubmitButton() {
	SubmitButton.click();
}
}
