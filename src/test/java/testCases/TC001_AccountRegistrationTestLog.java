package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTestLog extends  BaseClass
{
	@Test(groups={"Regression", "Master"})
	public void verify_account_registration()
	{
		logger.info("**** Starting TC001_AccountRegistrationTestLog ****");
		
		try
		{
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		logger.info("Clicked on my account link");
		
		hp.clickRegister();
		logger.info("Clicked on register link");
		
		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
//		regpage.setFirstName("Priyanka");
//		regpage.setLastName("Srivastava");
//		regpage.setEmail("abcpriyanka@gmail.com");
		regpage.setFirstName(randomString().toUpperCase());
		regpage.setLastName(randomString().toUpperCase());
		regpage.setEmail(randomString()+"@gmail.com"); //randomly generated the email 
		
//		regpage.setTelephone("1234567890");
		regpage.setTelephone(randomNumber());
		
//		regpage.setPassword("abc07");
//		regpage.setCnfrmPassword("abc07");
		String password = randomAlphaNumeric();
		regpage.setPassword(password);
		regpage.setCnfrmPassword(password);
		
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		
		logger.info("Clicked on expected message.......");
		String cnfrmationMsg = regpage.getConfirmationMsg();
		if(cnfrmationMsg.equals("Your Account Has Been Created!"))
		{
			Assert.assertTrue(true);
		}
		else
		{
			logger.error("Test failed....");
			logger.debug("Debug logs....");
			Assert.assertTrue(false);
		}
		//Assert.assertEquals(cnfrmationMsg, "Your Account Has Been Created!");
		}
		
		catch(Exception e)
		{
			Assert.fail();
		}
		
		logger.info("**** Finished TC001_AccountRegistrationTestLog ****");
	}
}
