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
import pom.CreateProductPage;
import pom.HomePage;
import pom.LoginPage;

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
		
		LoginPage lp=new LoginPage(driver);
	    lp.getUsername().sendKeys(USERNAME);
		lp.getPassword().sendKeys(PASSWORD);
		lp.getSignIn().click();
				
		HomePage hp=new HomePage(driver);
		hp.getCampaign().click();
		
		CreateProductPage cpp=new CreateProductPage(driver);
		cpp.getProductName().sendKeys(PRODUCT_NAME+r);
		WebElement element =cpp.getProductCategory();
		wduo.select(element, DROPDOWN1);
		WebElement element2 = cpp.getQuantity();
		element2.clear();
		element2.sendKeys(QUANTITY);
		WebElement element3 = cpp.getPrice();
		element3.clear();
		element3.sendKeys(PRICE);
		WebElement element4 =cpp.getVendor();
		wduo.select(element4, DROPDOWN2);
		cpp.getAddProductButton().click();
		
		 WebElement UserIcon =hp.getUserIcon();
		 wduo.clickOnWebElement(driver, UserIcon);
	     hp.getLogout().click();
		 driver.quit();
	}
}
