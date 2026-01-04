package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
@FindBy(xpath="//input[@name='email']") WebElement loginemail;	
@FindBy(xpath="//input[@name='password']") WebElement loginpwd;
@FindBy(xpath="//input[@value='Login']") WebElement loginbtn;
public void setemail(String email)
{
	loginemail.sendKeys(email);
}
public void setpwd(String pwd)
{
	loginpwd.sendKeys(pwd);
}
public void clickloginbtn()
{
	loginbtn.click();
}
}
