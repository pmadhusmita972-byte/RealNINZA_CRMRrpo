package listenerUtility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import config.BaseClass;

public class ListenerImplementation implements ITestListener,ISuiteListener
{
	public ExtentSparkReporter spark;
	public ExtentReports report;
	public ExtentTest test;

	public void onStart(ISuite suite) 
	{
		Reporter.log("Report config",true);
		Date d=new Date();
		String newDate = d.toString().replace(" ", "_").replace(":", "_");
		spark=new ExtentSparkReporter("./advanceReport/report_"+newDate+".html");
		spark.config().setDocumentTitle("CRM");
		spark.config().setReportName("NINZA CRM Reports");
		spark.config().setTheme(Theme.DARK);
		
		report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows11");
		report.setSystemInfo("browser", "edge");
	}

	public void onFinish(ISuite suite)
	{
		report.flush();
		Reporter.log("Execution backup",true);
	}

	public void onTestStart(ITestResult result) 
	{
		test = report.createTest(result.getMethod().getMethodName());
		test.log(Status.INFO, "=Execution has started");
		Reporter.log("Execution starts",true);
	}

	public void onTestSuccess(ITestResult result) 
	{
		Reporter.log("Execution Successfully done",true);
		test.log(Status.PASS, "=Execution completed");
	}

	public void onTestFailure(ITestResult result) 
	{
		String testname = result.getMethod().getMethodName();
		Reporter.log("Execution failed",true);
		Date d=new Date();
		String newDate = d.toString().replace(" ", "_").replace(":", "_");
		
		TakesScreenshot ts=(TakesScreenshot)BaseClass.Sdriver;
		String temp = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(temp,testname+newDate);
		test.log(Status.FAIL, "=Execution failed");
		
	}
	public void onTestSkipped(ITestResult result) 
	{
		Reporter.log("Execution Skipped",true);
		test.log(Status.SKIP, "=Execution skipped");
	}
	

}
