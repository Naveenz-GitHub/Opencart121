package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	
	public HomePage(WebDriver driver)  //Inheritance
	{
		super(driver);
	}

@FindBy(xpath="//span[text()='My Account']") WebElement myaccount;
@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']/li/a[text()='Register']") WebElement register;
@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//li/a[text()='Login']") WebElement login;

public void clickMyaccount()
{
	myaccount.click();
}

public void clickRegister() {
	register.click();
	
}
public void clickLogin()
{
	login.click();;
}
}
