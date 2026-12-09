package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass
{
	//for mentioning the data provider class add one more parameter that is dataproviderclass
	//why we need to add data provider class
	//bcz data provider class present in other package or another class
	//if data provider is created in the same class then no need to mention it
	
	//getting data provider from different class
	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class, groups="Datadriven" ) 
	public void verify_loginDDT(String email, String pwd, String expres)
	{
		logger.info("***** Starting TC003_LoginDDT *****");
		
		try
		{
		//Home page
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		hp.clickLogin();
				
				//Login Page
				LoginPage lp = new LoginPage(driver);
				lp.setemail(email); //these are comes from properties file that's why we have written in double quotes
				lp.setpassword(pwd);
				lp.btnlogin();
				
				//Account Page
				MyAccountPage maccp = new MyAccountPage(driver);
				boolean targetpage = maccp.isMyAccountPageExists();
				
				//conditions:
				/*
				 Data is valid - login success - test pass - logout
				  				 login failed - test fail
				 
				 Data is invalid - login success - test fail - logout
				                   login failed - test passed 
				 */
				
				if(expres.equalsIgnoreCase("Valid"))
				{
					if(targetpage==true)
					{
						maccp.clicklogout();
						Assert.assertTrue(true);
					}
					else
					{
						Assert.assertTrue(false);
					}
				}
				
				if(expres.equalsIgnoreCase("Invalid"))
				{
					if(targetpage==true)
					{
						maccp.clicklogout();
						Assert.assertTrue(false);//put in last bcz after assertion completed next statement will not execute properly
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
				logger.info("***** Finish TC003_LoginDDT *****");
	}
}
