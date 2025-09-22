package practice;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class CreateProduct {

	public static void main(String[] args) 
	{
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("http://49.249.28.218:8098/");
		Random r=new Random();
		int ref = r.nextInt(1000);
		//login
	    driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		//create product
		driver.findElement(By.xpath("//a[text()='Products']")).click();
		driver.findElement(By.xpath("//span[text()='Add Product']")).click();
		driver.findElement(By.name("productId")).sendKeys("Prod_01");
		driver.findElement(By.name("productName")).sendKeys("A"+ref);
		WebElement ele = driver.findElement(By.name("productCategory"));
		Select s = new Select(ele); 
		s.selectByValue("Furniture");
		WebElement ele1 = driver.findElement(By.name("quantity"));
		ele1.clear();
		ele1.sendKeys("50");
		WebElement ele2 = driver.findElement(By.name("price"));
		ele2.clear();
		ele2.sendKeys("100.0");
		WebElement ele3 = driver.findElement(By.name("vendorId"));
		Select s2 = new Select(ele3); 
		s2.selectByValue("VID_004");
		
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		
		//logout
		WebElement ele4 = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions a=new Actions(driver);
		a.moveToElement(ele4).perform();
		WebElement ele5 = driver.findElement(By.xpath("//div[@class='dropdown-item logout']"));
        a.moveToElement(ele5).click();
				
		//close the browser
		driver.quit();
	}
}
