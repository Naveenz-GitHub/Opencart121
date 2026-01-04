package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;


public class TC003_LoginDDT extends BaseClass {
	
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class, groups="Datadriven") //getting data provider from different class
	public void verify_LoginDDT(String email, String pwd, String exp)
	{
		logger.info("********Started TC_003_LoginDDT*********");
	try
	{
	HomePage hp = new HomePage(driver);
	hp.clickMyaccount();
	hp.clickLogin();
	logger.info("Clicked Login");
	
	//LoginPage
	LoginPage lp = new LoginPage(driver);
	lp.setemail(email);
	lp.setpwd(pwd);
	lp.clickloginbtn();
	
	//MyAccount
	MyAccountPage macc = new MyAccountPage(driver);
	boolean targetpage=macc.isMyAccountPageExists();
	
	if(exp.equalsIgnoreCase("Valid"))
	{
		if(targetpage==true)
		{
			macc.clickLogout();
			Assert.assertTrue(true);
		}
		else
		{
			Assert.assertTrue(false);
		}
	}
	if(exp.equalsIgnoreCase("Invalid"))
	{
		if(targetpage==true)
		{
			macc.clickLogout();
			Assert.assertTrue(false);
		}
		else
		{
			Assert.assertTrue(true);
		}
	}
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("********Finished TC_003_LoginDDT*********");
	}
}
