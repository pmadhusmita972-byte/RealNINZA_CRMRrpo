package testNG;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class HardAssertion 
{
	@Test
	public void pro()
	{
		String ExpectedResult="demo web shop";
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		String ActualResult = driver.getTitle();
        assertEquals(ActualResult,ExpectedResult);
		Reporter.log("test1",true);
		Reporter.log("test2",true);
		
	}


}
