package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageContactPage {
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-contact' and @class=' nav-link']") WebElement ContactMoreInfo;
	@FindBy(xpath="//i[@class='fas fa-edit']") WebElement Action;
	@FindBy(xpath="//input[@id='phone']") WebElement Phone;
	@FindBy(xpath="//input[@id='email']") WebElement Email;
	@FindBy(xpath="//textarea[@id='content']") WebElement Adress;
	@FindBy(xpath="//textarea[@name='del_time']") WebElement DeliveryTime;
	@FindBy(xpath="//input[@name='del_limit']") WebElement DeliveryChargeLimit;
	@FindBy(xpath="//button[@type='submit']") WebElement Update;
	@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']") WebElement Alert;
	public WebDriver driver;
	public ManageContactPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public void moreinfo()
	{
		ContactMoreInfo.click();
	}
	public void Action()
	{
		Action.click();
	}
	public void Phone(String newPhoneNumber)
	{
		Phone.clear();
		Phone.sendKeys(newPhoneNumber);
	}
	public void Email(String newEmail)
	{
		Email.clear();
		Email.sendKeys(newEmail);
	}
	public void Adress(String newAdress)
	{
		Adress.clear();
		Adress.sendKeys(newAdress);
	}
	public void DeliveryTime(String newDeliveryTime)
	{
		DeliveryTime.clear();
		DeliveryTime.sendKeys(newDeliveryTime);
	}
	public void DeliveryChargeLimit(String newDeliveryChargeLimit)
	{
		DeliveryChargeLimit.clear();
		DeliveryChargeLimit.sendKeys(newDeliveryChargeLimit);
	}
	public boolean isUpdateButtonDisplayed() {
		return Update.isDisplayed();
	}
	public void Update()
	{
		Update.click();
	}
	public boolean isAlertDisplayed() 
	{
		return Alert.isDisplayed();
	}
}
