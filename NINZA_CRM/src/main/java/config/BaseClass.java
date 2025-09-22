package config;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import com.beust.jcommander.Parameter;

import genericUtility.ExcelFileUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebdriverUtility;
import io.github.bonigarcia.wdm.WebDriverManager;
import pom.HomePage;
import pom.LoginPage;

public class BaseClass 
{
	public WebDriver driver=null;
	public static WebDriver Sdriver;
	public PropertiesFileUtility pfuo=new PropertiesFileUtility();
	public WebdriverUtility wduo=new WebdriverUtility();
	public ExcelFileUtility efuo=new ExcelFileUtility();
	public JavaUtility juo=new JavaUtility();
	
	@BeforeSuite(groups = {"smoke","integration"})
	public void beforeSuite()
	{
		Reporter.log("db connection", true);
	}
	@AfterSuite(groups = {"smoke","integration"})
	public void afterSuite()
	{
		Reporter.log("close db connection", true);
	}
	@BeforeTest(groups = {"smoke","integration"})
	public void beforeTest() 
	{
		Reporter.log("parallel execution", true);
	}
	@AfterTest(groups = {"smoke","integration"})
	public void afterTest()
	{
		Reporter.log("parallel execution", true);
	}
	//@Parameters("BROWSER")
	@BeforeClass
	public void beforeClass() throws IOException    //public void beforeClass(String browser) throws IOException
	{
		//String BROWSER=browser;
		String BROWSER = pfuo.toReadDataFromPropertiesFile("browser");
		if(BROWSER.equalsIgnoreCase("chrome"))
		{
	
			driver=new ChromeDriver();
		}
	else if(BROWSER.equalsIgnoreCase("firefox"))
		{
			driver=new FirefoxDriver();
		}
	else if(BROWSER.equalsIgnoreCase("Edge"))
		{
		//WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
		}
	else if(BROWSER.equalsIgnoreCase("safari"))
		{
			driver=new SafariDriver();
		}
		Sdriver=driver; //passing driver ref. to Static driver
	}
	@AfterClass
	public void afterClass()
	{
		driver.quit();
	}
	@BeforeMethod
	public void beforeMethod() throws IOException
	{
		LoginPage lp=new LoginPage(driver);
		String URL = pfuo.toReadDataFromPropertiesFile("url");
		String USERNAME = pfuo.toReadDataFromPropertiesFile("username");
		String PASSWORD = pfuo.toReadDataFromPropertiesFile("password");
		driver.manage().window().maximize();
		wduo.waitForPageToLoad(driver);
		driver.get(URL);
	   lp.getUsername().sendKeys(USERNAME);
	   lp.getPassword().sendKeys(PASSWORD);
	   lp.getSignIn().click();
	}
	@AfterMethod
	public void afterMethod()
	{
		HomePage hp=new HomePage(driver);
		WebElement UserIcon =hp.getUserIcon();
		wduo.clickOnWebElement(driver, UserIcon);
        hp.getLogout().click();
	}
}
