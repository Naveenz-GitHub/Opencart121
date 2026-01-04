package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{
				
				
		@Test(groups={"Master","Regression"})
		public void verify_account_registration() throws InterruptedException
		{
			logger.info("***********Starting TC001_AccountRegistrationTest***********");
			try
			{
			HomePage hp = new HomePage(driver);
			hp.clickMyaccount();
			logger.info("Clicked on MyAccount");
			hp.clickRegister();
			logger.info("Clicked on Register Link");
			
			logger.info("Providing Customer details..");
			AccountRegistrationPage regpage= new AccountRegistrationPage(driver);
			regpage.setfirstname(randomString().toUpperCase());
			regpage.setlasttname(randomString().toUpperCase());
			regpage.setemail(randomString()+"@gmail.com");
			String pswdd=randomalphanumeric();
			regpage.settelephone(randomnumbers());
			regpage.setpassword(pswdd);
			regpage.setcfpassword(pswdd);
			regpage.clickchkbox();
			Thread.sleep(5000);
			regpage.clicksbtn();
			
			logger.info("Validating Expected Message");
			String confmsg=regpage.getconfirmationmsg();
			if(confmsg.equals("Your Account Has Been Created!"))
			{
				Assert.assertTrue(true);
				
			}
			else
			{
				logger.error("Test failed");
				logger.debug("Debug Logs..");
				Assert.fail();
			}
			//Assert.assertEquals(confmsg, "Your Account Has Been Created!");
			}
			catch(Exception e)
			{
				Assert.fail();
			}
			logger.info("***********Finished TC001_AccountRegistrationTest***********");
			}
		
}
