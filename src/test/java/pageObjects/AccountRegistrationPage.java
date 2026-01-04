package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{
	
	public AccountRegistrationPage(WebDriver driver)
	{
		super(driver);
	}
	
@FindBy(xpath="//input[@name='firstname']") WebElement firstname;
@FindBy(xpath="//input[@name='lastname']") WebElement lastname;
@FindBy(xpath="//input[@name='email']") WebElement email;
@FindBy(xpath="//input[@name='telephone']") WebElement telephone;
@FindBy(xpath="//input[@name='password']") WebElement password;
@FindBy(xpath="//input[@name='confirm']") WebElement confirmpwd;
@FindBy(xpath="//input[@type='checkbox']") WebElement checkbox;
@FindBy(xpath="//input[@type='submit']") WebElement submitbtn;
@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']") WebElement msgconfirmation;

public void setfirstname(String fname)
{
	firstname.sendKeys(fname);
}
public void setlasttname(String lname)
{
	lastname.sendKeys(lname);
}
public void setemail(String vemail)
{
	email.sendKeys(vemail);
}
public void settelephone(String tlno)
{
	telephone.sendKeys(tlno);
}
public void setpassword(String pwd)
{
	password.sendKeys(pwd);
}
public void setcfpassword(String pwd)
{
	confirmpwd.sendKeys(pwd);
}
public void clickchkbox()
{
	checkbox.click();
}
public void clicksbtn()
{
	submitbtn.click();
}
public String getconfirmationmsg()
{
	try {
		return(msgconfirmation.getText());
	}
	catch(Exception e)
	{
		return e.getMessage();
	}
}
}
