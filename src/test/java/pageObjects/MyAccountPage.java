package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {
	
	public MyAccountPage(WebDriver driver)
	{
		super(driver);
	}
@FindBy(xpath="//div[@id='content']/h2[1]") WebElement heading; //Validating MyAccount Page heading
@FindBy(xpath="//a[text()='Logout' and @class='list-group-item']") WebElement logout;
public boolean isMyAccountPageExists()
{
	try
	{
		return (heading.isDisplayed());
	}
	catch(Exception e)
	{
		return false;
	}	
}

public void clickLogout()
{
	logout.click();
}
}
