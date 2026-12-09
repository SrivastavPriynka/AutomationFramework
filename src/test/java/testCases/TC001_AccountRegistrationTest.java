package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends  BaseClass{
	
	@Test
	public void verify_account_registration()
	{
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		hp.clickRegister();
		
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
		
		String cnfrmationMsg = regpage.getConfirmationMsg();
		Assert.assertEquals(cnfrmationMsg, "Your Account Has Been Created!");
	}
}
