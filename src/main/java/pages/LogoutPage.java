package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPage {
@FindBy(xpath="//a[@class='nav-link' and @data-toggle='dropdown']") WebElement AdminButton;
@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/logout' and @class='dropdown-item']")WebElement LogoutButton;
@FindBy(xpath="// button[@type='submit']")WebElement SignInButton;
public WebDriver driver;
public LogoutPage (WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
}
public void clickAdminButton() {
	AdminButton.click();
}
public void clickLogoutButton() {
	LogoutButton.click();
}
public boolean isSignInButtonDisplayed() {
	return SignInButton.isDisplayed();
}

}
