package implementationOfPropAndExcel;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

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
import org.openqa.selenium.support.ui.Select;

public class CreateProduct {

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
		
		FileInputStream fis1=new FileInputStream("C:\\Users\\pmadh\\OneDrive\\Desktop\\Book1.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh = wb.getSheet("Sheet3");
		String PRODUCT_NAME = sh.getRow(1).getCell(0).getStringCellValue();
		String DROPDOWN1 = sh.getRow(1).getCell(1).getStringCellValue();
		String QUANTITY = sh.getRow(1).getCell(2).getStringCellValue();
		String PRICE = sh.getRow(1).getCell(3).getStringCellValue();
		String DROPDOWN2 = sh.getRow(1).getCell(4).getStringCellValue();
		wb.close();
		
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
		
		//create product
		driver.findElement(By.xpath("//a[text()='Products']")).click();
		driver.findElement(By.xpath("//span[text()='Add Product']")).click();
		driver.findElement(By.name("productName")).sendKeys(PRODUCT_NAME+ref);
		WebElement ele = driver.findElement(By.name("productCategory"));
		Select s = new Select(ele); 
		s.selectByValue(DROPDOWN1);
		driver.findElement(By.name("quantity")).sendKeys(QUANTITY);
		driver.findElement(By.name("price")).sendKeys(PRICE);
		WebElement ele3 = driver.findElement(By.name("vendorId"));
		Select s2 = new Select(ele3); 
		s2.selectByValue(DROPDOWN2);
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		
		//logout
		WebElement ele4 = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions a=new Actions(driver);
		a.moveToElement(ele4).click().perform();
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		//close the browser
		driver.quit();
	}
}
