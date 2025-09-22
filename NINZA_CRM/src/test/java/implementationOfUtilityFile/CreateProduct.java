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

public class CreateProduct {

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
		
		String PRODUCT_NAME = efuo.toReadDataFromExcelFile("Sheet3", 1, 0);
		String DROPDOWN1 = efuo.toReadDataFromExcelFile("Sheet3", 1, 1);
		String QUANTITY = efuo.toReadDataFromExcelFile("Sheet3", 1, 2);
		String PRICE = efuo.toReadDataFromExcelFile("Sheet3", 1, 3);
		String DROPDOWN2 = efuo.toReadDataFromExcelFile("Sheet3", 1, 4);
		
		int r = juo.getRandom();
		
		driver.manage().window().maximize();
		wduo.waitForPageToLoad(driver);
		driver.get(URL);
		
        driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		driver.findElement(By.xpath("//a[text()='Products']")).click();
		driver.findElement(By.xpath("//span[text()='Add Product']")).click();
		driver.findElement(By.name("productName")).sendKeys(PRODUCT_NAME+r);
		WebElement ele = driver.findElement(By.name("productCategory"));
		wduo.select(ele, DROPDOWN1);
		driver.findElement(By.name("quantity")).sendKeys(QUANTITY);
		driver.findElement(By.name("price")).sendKeys(PRICE);
		WebElement ele2 = driver.findElement(By.name("vendorId"));
		wduo.select(ele2, DROPDOWN2);
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		
		WebElement ele3 = driver.findElement(By.xpath("//div[@class='user-icon']"));
		wduo.clickOnWebElement(driver, ele3);
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.quit();
	}
}
