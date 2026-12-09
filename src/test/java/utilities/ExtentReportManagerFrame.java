package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;


import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class ExtentReportManagerFrame implements ITestListener
{
	public ExtentSparkReporter sparkReporter;
	public ExtentReports extent;
	public ExtentTest test;
	
	String repName;
	
	public void onStart(ITestContext testContext) //testContext means which test method we got executed
	{
		/*
		 SimpleDateFormat df = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
		Date dt = new Date();
		String currentSimpleDateFormat = df.format(dt);
		 */
		
		//instead of above code .... we can write below code
		//create an object for time stamp
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date()); //time stamp
		repName = "Test-Report-" + timeStamp + ".html";
		sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName); //specify location of the report
		
		sparkReporter.config().setDocumentTitle("Opencart automation report"); //tab title of the report
		sparkReporter.config().setReportName("Opencart functional testiong"); //name of the report
		sparkReporter.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Application", "opencart");
		extent.setSystemInfo("Module", "Admin");
		extent.setSystemInfo("Sub Module", "Customers");
		extent.setSystemInfo("User Name", System.getProperty("user.name")); //get tester name
		extent.setSystemInfo("Environment", "QA");
	    
		//getting os name dynamically
		String os = testContext.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("Operating System", os);
		
		//getting browser name dynamically
		String browser = testContext.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Brwser Name", browser);
		
		//if groups is available then print group name also in the report
		List<String> includeGroups = testContext.getCurrentXmlTest().getIncludedGroups();
		if(!includeGroups.isEmpty())
		{
			extent.setSystemInfo("Groups: ", includeGroups.toString());
		}
	}
	
	public void onTestSuccess(ITestResult result) 
	{
	   test = extent.createTest(result.getTestClass().getName()); //get name of the class
	   test.assignCategory(result.getMethod().getGroups()); //get method and group
	   test.log(Status.PASS, result.getName()+ "gor successfully executed!");// write message
	 }
	
	public void onTestFailure(ITestResult result) 
	{
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.FAIL, result.getName()+"got failed!");
		test.log(Status.INFO, result.getThrowable().getMessage());
		
		try
		{
			String imgPath = new BaseClass().captureScreen(result.getName());
			test.addScreenCaptureFromPath(imgPath);
		}
		catch(IOException e1)
		{
			e1.printStackTrace();
		}
	}
	
	public void onTestSkipped(ITestResult result) 
	{
	    test = extent.createTest(result.getTestClass().getName());
	    test.assignCategory(result.getMethod().getGroups());
	    test.log(Status.SKIP, result.getName() + " got skipped");
	    test.log(Status.INFO, result.getThrowable().getMessage());
	 }
	
	public void onFinish(ITestContext context) 
	{
		extent.flush();
		
		//this will automatically open the report after finish
		String pathOfExtentReport = System.getProperty("user.dir")+"\\reports\\"+repName;
		File extentReport = new File(pathOfExtentReport);
		
		try
		{
			//this will automatically open my report on browser
			Desktop.getDesktop().browse(extentReport.toURI());
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		
		//if you want to send the report to your time as soon as your report is generated
		
		/*
		try
		{
			URL url = new URL("file:///"+ System.getProperty("user.dir")+".\\reports\\"+repName);
			
			//create the email message
			//for that email add email dependency --> search on meaven repo : apache email
			ImageHtmlEmail email = new ImageHtmlEmail();
			email.setDataSourceResolver(new DataSourceUrlResolver(url));
			email.setHostName(".googleemail.com");
			email.setSmtpPort(465);
			//who is sending an email
			email.setAuthenticator(new DefaultAuthenticator("shivyanka01@gmail.com", "Password"));
			email.setSSLOnConnect(true);
			email.setFrom("shivyanka01@gmail.com"); //sender
			email.setSubject("Test results");
			email.setMsg("Please find attached report....");
			email.addTo("srivastavapriyanka712000@gmail.com"); //receiver
			email.attach(url, "extent report", "Please check report");
			email.send(); //send the email
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		*/
		
	  }
	  
}
