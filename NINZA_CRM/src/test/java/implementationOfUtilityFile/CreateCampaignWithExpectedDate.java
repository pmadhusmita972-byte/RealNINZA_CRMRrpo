package implementationOfUtilityFile;


import java.io.IOException;
import org.openqa.selenium.By;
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
		
	    driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	
		driver.findElement(By.xpath("//button[@class='btn btn-info']")).click();
		driver.findElement(By.name("campaignName")).sendKeys(CAMPAIGN_NAME);
		driver.findElement(By.name("targetSize")).sendKeys(TARGET_SIZE);
		driver.findElement(By.name("expectedCloseDate")).sendKeys(juo.toGetExpectedDate(30));
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	
		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		wduo.waitForVisibilityOfWebElement(driver,toastmsg );
		String msg=toastmsg.getText();
		if(msg.contains(CAMPAIGN_NAME))
		{
			System.out.println("Campaign with Expected date created");
		}
		else
		{
			System.out.println("Campaign with Expected date not created");
		}
		
		WebElement ele = driver.findElement(By.xpath("//div[@class='user-icon']"));
		wduo.clickOnWebElement(driver, ele);
        driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.quit();
	}

}
