package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest  extends BaseClass{
	
	@Test(groups={"Sanity","Master"})
	public void verify_login()
	{
		//HomePage
		logger.info("*****Started TC002_LoginTest******");
		try {
	
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		hp.clickLogin();
		logger.info("Clicked Login");
		
		//LoginPage
		LoginPage lp = new LoginPage(driver);
		lp.setemail(p.getProperty("email"));
		lp.setpwd(p.getProperty("pwd"));
		lp.clickloginbtn();
		
		//MyAccount
		MyAccountPage macc = new MyAccountPage(driver);
		boolean targetpage=macc.isMyAccountPageExists();
		
		Assert.assertEquals(targetpage, true, "Login Failed");
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("*****Fnished TC002_LoginTest******");
	}
}
