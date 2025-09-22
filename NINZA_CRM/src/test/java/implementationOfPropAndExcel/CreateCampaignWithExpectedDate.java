package implementationOfPropAndExcel;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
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

public class CreateCampaignWithExpectedDate {

	public static void main(String[] args) throws IOException
	{
		FileInputStream fis=new FileInputStream("./src\\test\\resources\\commonData.properties");
		Properties prop=new Properties();
		prop.load(fis);
		
	    String BROWSER = prop.getProperty("browser");
	    String URL = prop.getProperty("url");
		String USERNAME = prop.getProperty("username");
		String PASSWORD = prop.getProperty("password");
			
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
		
		FileInputStream fis1=new FileInputStream("");
		
	    //navigate to application
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get(URL);
		
		//login
	    driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		//create campaign with Expected date
		driver.findElement(By.xpath("//button[@class='btn btn-info']")).click();
		driver.findElement(By.name("campaignName")).sendKeys("Campaign Ma");
		driver.findElement(By.name("targetSize")).sendKeys("70");

		Date d=new Date();
		SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");
		sim.format(d);
		Calendar calendar = sim.getCalendar();
		calendar.add(calendar.DAY_OF_MONTH, 15);
		String requiredDate = sim.format(calendar.getTime());
		driver.findElement(By.name("expectedCloseDate")).sendKeys(requiredDate);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		//verification
		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOf(toastmsg));
		String msg=toastmsg.getText();
		if(msg.contains("Campaign Ma"))
		{
			System.out.println("Campaign with Expected date created");
		}
		else
		{
			System.out.println("Campaign with Expected date not created");
		}
		//logout
		WebElement ele = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions a=new Actions(driver);
		a.moveToElement(ele).click().perform();
        driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.quit();
	}

}
