package implementationOfPropAndExcel;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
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

public class CreateCampaignWithMandatoryFieldsTest {

	public static void main(String[] args) throws IOException 
	{
		//PROPERTIES FILE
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
		//Reading data from excel
		FileInputStream fis1=new FileInputStream("C:\\Users\\pmadh\\OneDrive\\Desktop\\Book1.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh = wb.getSheet("Sheet1");
		String CAMPAIGNNAME = sh.getRow(1).getCell(0).getStringCellValue();
		String TARGETSIZE = sh.getRow(1).getCell(1).getStringCellValue();
		
		//This will create random numbers 1000 for each execution
		Random r=new Random();
		int ref = r.nextInt(1000);
			
	    //navigate to application
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get(URL);	
		
		//login
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		

		//create campaign with mandatory fields
		driver.findElement(By.xpath("//button[@class='btn btn-info']")).click();
		driver.findElement(By.name("campaignName")).sendKeys(CAMPAIGNNAME+r);
		driver.findElement(By.name("targetSize")).sendKeys(TARGETSIZE);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		
		//verify toast message
		WebElement msg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(msg));
		if(msg.getText().contains(CAMPAIGNNAME))
			System.out.println("Campaign Created");
		else
			System.out.println("Campaign Not Created");
		driver.findElement(By.xpath("//button[@aria-label='close']")).click();
		
		//logout
		WebElement ele = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions a=new Actions(driver);
		a.moveToElement(ele).click().perform();
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		
		//close the browser
		driver.quit();
		

	}

}
