package testNG;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Sample 
{
	@Test
	public void test1()
	{
		Reporter.log("testscript1 done", true);
	}
	@Test
	public void test2()
	{
		Reporter.log("testscript2 done", true);
	}
	@Test
	public void test3()
	{
		Reporter.log("testscript3 done", true);
	}
	@BeforeSuite
	public void beforeSuite()
	{
		Reporter.log("db connection", true);
	}
	@AfterSuite
	public void afterSuite()
	{
		Reporter.log("close db connection", true);
	}
	@BeforeTest
	public void beforeTest()
	{
		Reporter.log("parallel execution", true);
	}
	@AfterTest
	public void afterTest()
	{
		Reporter.log("parallel execution", true);
	}
	@BeforeClass
	public void beforeClass()
	{
		Reporter.log("launching browser", true);
	}
	@AfterClass
	public void afterClass()
	{
		Reporter.log("closing browser", true);
	}
	@BeforeMethod
	public void beforeMethod()
	{
		Reporter.log("login to application", true);
	}
	@AfterMethod
	public void afterMethod()
	{
		Reporter.log("logout from application", true);
	}

}
