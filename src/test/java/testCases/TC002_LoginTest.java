package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass{
	
	@Test(groups={"Sanity", "Master"})
	public void verify_login()
	{
		logger.info("***** Strating TC002_LoginTest ******");
		
		//I will put whole code in try catch block
		try {
		//Home page
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		hp.clickLogin();
		
		//Login Page
		LoginPage lp = new LoginPage(driver);
		lp.setemail(pr.getProperty("email")); //these are comes from properties file that's why we have written in double quotes
		lp.setpassword(pr.getProperty("password"));
		lp.btnlogin();
		
		//Account Page
		MyAccountPage maccp = new MyAccountPage(driver);
		boolean targetpage = maccp.isMyAccountPageExists();
		Assert.assertEquals(targetpage, true, "Login failed");//if method is passed then passed if method is failed then "Login failed" method is displayed
		//Assert.assertTrue(targetpage);//you can put this also
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		logger.info("***** Finished TC002_LoginTest *****");
	}
}
