package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager; //log4j

public class BaseClass
{
	
	public static WebDriver driver;
	public Logger logger; //Log4j
	public Properties pr;
	
	@BeforeClass(groups= {"Sanity", "Regression", "Master"})
	@Parameters({"os", "browser"})
	public void setup(String os, String br) throws IOException
	{
		//Loading config.properties file
		FileReader fr = new FileReader("./src//test//resources//config.properties");
		//create object for properties class
		pr=new Properties();
		pr.load(fr); //we will capture the from properties file
		
		//this particular method will get the class name and for that particular class  it  will get the logger
		// and store it into the variable
		logger = LogManager.getLogger(this.getClass()); //dynamically we will getting the name of the class
		
		//this is for remote environment
		//in config.properties ---> environment pass as "Remote"
		
		//os
		if(pr.getProperty("execution_env").equalsIgnoreCase("remote"))
		{
			//if the execution is remote then set Grid environment
			DesiredCapabilities cap = new DesiredCapabilities();
			
			//os
			if(os.equalsIgnoreCase("windows"))
			{
				cap.setPlatform(Platform.WIN11);
			}
			else if(os.equalsIgnoreCase("linux"))
			{
				cap.setPlatform(Platform.LINUX);
			}
			else if(os.equalsIgnoreCase("mac"))
			{
				cap.setPlatform(Platform.MAC);
			}
			else
			{
				System.out.println("No Matching OS");
				return;
			}
			
			
			//browser
			switch(br.toLowerCase())
			{
			case "chrome" : cap.setBrowserName("chrome"); break;
			case "edge" : cap.setBrowserName("MicrosoftEdge"); break;
			case "firefox" : cap.setBrowserName("firefox"); break;
			default : System.out.println("No Matching Browser"); return;
			}
			
			driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), cap);
		}
		
		
		//this is for local environment
		if(pr.getProperty("execution_env").equalsIgnoreCase("local"))
		{
			switch(br.toLowerCase())
			{
			case "chrome" : driver = new ChromeDriver(); break;
			case "edge" : driver = new EdgeDriver(); break;
			case "firefox" : driver = new FirefoxDriver(); break; // continue the further statement
			default : System.out.println("Invalid Browser name......."); return; //return means totally exit from the execution 
			}
		}
		
		
		//driver = new ChromeDriver(); //if you already stored some cookies info. it delete all
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(pr.getProperty("appURL")); //reading url from properties file
		//driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
	}
	
	@AfterClass(groups= {"Sanity", "Regression", "Master"})
	public void teardown()
	{
		driver.quit();
	}
	
	//for generate random string
		public String randomString()
		{
			String generatedstring = RandomStringUtils.randomAlphabetic(5); //how many characters you should have in string like 4, 5 , 8 etc
			return generatedstring;
		}
		
		//for number
		public String randomNumber()
		{
			String generatednum = RandomStringUtils.randomNumeric(10); //how many characters you should have in string like 4, 5 , 8 etc
			return generatednum;
		}
		
		//for random alpha numeric
		public String randomAlphaNumeric()
		{
			String generatedstring = RandomStringUtils.randomAlphabetic(3); //how many characters you should have in string like 4, 5 , 8 etc
			 String generatednum = RandomStringUtils.randomNumeric(3); //how many characters you should have in string like 4, 5 , 8 etc
//			return (generatedstring+generatednum); //concatinate two variables
			return (generatedstring+"@"+generatednum); // if you want to add some special character then you can add simply like this
		}
		
		public String captureScreen(String tname) throws IOException
		{
			String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
			TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
			
			File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
			String targetFilePath = System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
			
			File targetFile = new File(targetFilePath);
			sourceFile.renameTo(targetFile);
			
			return targetFilePath;
			
		}
}
