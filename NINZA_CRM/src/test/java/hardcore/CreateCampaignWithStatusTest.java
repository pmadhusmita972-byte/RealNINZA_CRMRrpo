package hardcore;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateCampaignWithStatusTest {

	public static void main(String[] args) throws IOException 
	{
		    FileInputStream fis=new FileInputStream("C:\\Users\\pmadh\\OneDrive\\Desktop\\ADVANCE SELENIUM-GADDAM KAVYA MAM\\PROFILE.properties");
		    Properties prop=new Properties();
			prop.load(fis);
			String BROWSER = prop.getProperty("BROWSER");
			String URL = prop.getProperty("URL");
			String USERNAME = prop.getProperty("USERNAME");
			String PASSWORD = prop.getProperty("PASSWORD");
			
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
			
			       //navigate to application
					driver.manage().window().maximize();
					driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
					driver.get(URL);
					
					//login
					driver.findElement(By.id("username")).sendKeys(USERNAME);
					driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
					driver.findElement(By.xpath("//button[@type='submit']")).click();
					

					//create campaign with mandatory fields & Status
					driver.findElement(By.xpath("//button[@class='btn btn-info']")).click();
					driver.findElement(By.name("campaignName")).sendKeys("NewCampaignMandatory");
					driver.findElement(By.name("campaignStatus")).sendKeys("Active");
					WebElement element = driver.findElement(By.name("targetSize"));
					element.clear();
					element.sendKeys("78");
					driver.findElement(By.xpath("//button[@type='submit']")).click();
					
					
					//verify toast message
					WebElement msg = driver.findElement(By.xpath("//div[@role='alert']"));
					WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
					wait.until(ExpectedConditions.visibilityOf(msg));
					if(msg.getText().contains("NewCampaignMandatory"))
						System.out.println("Campaign Created");
					else
						System.out.println("Campaign Not Created");
					driver.findElement(By.xpath("//button[@aria-label='close']")).click();
					
					//logout
					WebElement ele = driver.findElement(By.xpath("//div[@class='user-icon']"));
					Actions a=new Actions(driver);
					a.moveToElement(ele).click().perform();
			        WebElement ele2 = driver.findElement(By.xpath("//div[@class='dropdown-item logout']"));
			        a.moveToElement(ele2).click();
					
					//close the browser
					driver.quit();
		
	}

}
