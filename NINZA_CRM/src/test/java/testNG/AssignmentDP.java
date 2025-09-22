package testNG;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class AssignmentDP 
{
	@DataProvider
	public Object[][] Flipkart() throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("C:\\Users\\pmadh\\OneDrive\\Desktop\\AssignmentFlipkart.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		int rowCount = sh.getLastRowNum();
		Object[][] obj=new Object[rowCount][2];
		for(int i=0;i<rowCount;i++)
		{
			obj[i][0]=sh.getRow(i+1).getCell(0).getStringCellValue();
			obj[i][1]=sh.getRow(i+1).getCell(1).getStringCellValue();
		}
		return obj;
	}
	@Test(dataProvider="Flipkart")
	public void login(String brand,String product) throws InterruptedException 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys(brand);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		String text1 = driver.findElement(By.xpath("//div[text()='Apple iPhone 13 (Starlight, 128 GB)']")).getText();
		String text2 = driver.findElement(By.xpath("//div[text()='Apple iPhone 13 (Blue, 128 GB)']")).getText();
		
		if(product.equals(text1))
		{
			String price1 = driver.findElement(By.xpath("//div[text()='Apple iPhone 13 (Starlight, 128 GB)']/../..//div[@class='Nx9bqj _4b5DiR']")).getText();
			System.out.println(text1+"-->"+price1);	
		}
		else if(product.equals(text2))
		{
			String price2 = driver.findElement(By.xpath("//div[text()='Apple iPhone 13 (Starlight, 128 GB)']/../..//div[text()='₹44,999']")).getText();
			System.out.println(text2+"-->"+price2);	
		}
		
	}

}
