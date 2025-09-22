package ImplementationOfPFileExcelUtilityPom;


import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import genericUtility.ExcelFileUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebdriverUtility;
import io.github.bonigarcia.wdm.WebDriverManager;
import pom.CreateCampaignPage;
import pom.HomePage;
import pom.LoginPage;

public class CreateCampaignWithExpectedDate {

	public static void main(String[] args) throws IOException
	{
		PropertiesFileUtility pfuo=new PropertiesFileUtility();
		ExcelFileUtility efuo=new ExcelFileUtility();
		WebdriverUtility wduo=new WebdriverUtility();
		JavaUtility juo=new JavaUtility();
		
		String BROWSER = pfuo.toReadDataFromPropertiesFile("browser");
		String URL = pfuo.toReadDataFromPropertiesFile("url");
		String USERNAME = pfuo.toReadDataFromPropertiesFile("username");
		String PASSWORD = pfuo.toReadDataFromPropertiesFile("password");
		
		WebDriver driver=null;
			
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
			WebDriverManager.edgedriver().setup();
				driver=new EdgeDriver();
			}
		else if(BROWSER.equalsIgnoreCase("safari"))
			{
				driver=new SafariDriver();
			}

		String CAMPAIGN_NAME = efuo.toReadDataFromExcelFile("Sheet1", 1, 0);
		String TARGET_SIZE = efuo.toReadDataFromExcelFile("Sheet1", 1, 1);
	   
		driver.manage().window().maximize();
		wduo.waitForPageToLoad(driver);
		driver.get(URL);
		
		//login
		LoginPage lp=new LoginPage(driver);
		lp.getUsername().sendKeys(USERNAME);
		lp.getPassword().sendKeys(PASSWORD);
		lp.getSignIn().click();
						
		//homepage
		HomePage hp=new HomePage(driver);
		hp.getCampaign().click();
		hp.getCreateCampaign().click();

		//create campaign with expected date 
		CreateCampaignPage ccp=new CreateCampaignPage(driver);
		ccp.getCampaignName().sendKeys(CAMPAIGN_NAME);
		ccp.getTargetSize().sendKeys(TARGET_SIZE);
		ccp.getExpectedCloseDate().sendKeys(juo.toGetExpectedDate(30));
		ccp.getCreateCampaignButton().click();
						
		WebElement Toastmsg=hp.getToastmsg();
		wduo.waitForVisibilityOfWebElement(driver,Toastmsg );
		String msg=Toastmsg.getText();
		if(msg.contains(CAMPAIGN_NAME))
		{
			System.out.println("Campaign with Expected date created");
		}
		else
		{
			System.out.println("Campaign with Expected date not created");
		}
		
        WebElement UserIcon =hp.getUserIcon();
		wduo.clickOnWebElement(driver, UserIcon);
        hp.getLogout().click();
		driver.quit();
	}

}
