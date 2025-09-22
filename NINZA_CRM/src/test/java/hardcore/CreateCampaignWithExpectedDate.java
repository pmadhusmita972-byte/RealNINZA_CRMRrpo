package hardcore;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateCampaignWithExpectedDate {

	public static void main(String[] args)
	{
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("http://49.249.28.218:8098/");
		
		//login
	    driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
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
		
		WebElement ele = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions a=new Actions(driver);
		a.moveToElement(ele).perform();
        driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.quit();
	}

}
