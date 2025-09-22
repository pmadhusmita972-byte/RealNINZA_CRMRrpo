package campaign;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import config.BaseClass;
import pom.CreateCampaignPage;
import pom.HomePage;

@Listeners(listenerUtility.ListenerImplementation.class)
public class CampaignTest extends BaseClass
{
	@Test(groups = "smoke")
	public void createCampaignTest() throws EncryptedDocumentException, IOException 
	{
		String CAMPAIGN_NAME = efuo.toReadDataFromExcelFile("Sheet1", 1, 0);
		String TARGET_SIZE = efuo.toReadDataFromExcelFile("Sheet1", 1, 1);
		
		HomePage hp=new HomePage(driver);
		hp.getCampaign().click();
		hp.getCreateCampaign().click();
		//create campaign with mandatory fields
		CreateCampaignPage ccp=new CreateCampaignPage(driver);
		ccp.getCampaignName().sendKeys(CAMPAIGN_NAME);
		WebElement Tsize = ccp.getTargetSize();
		Tsize.clear();
		Tsize.sendKeys(TARGET_SIZE);
		ccp.getCreateCampaignButton().click();		
		//validation
		WebElement Toastmsg=hp.getToastmsg();
		wduo.waitForVisibilityOfWebElement(driver, Toastmsg);
		String msg=Toastmsg.getText();
		System.out.println(msg);
		Assert.assertEquals(msg,"Campaign "+CAMPAIGN_NAME+" Successfully Added");
		
	}
	@Test(groups = "smoke")
	public void createCampaignWithStatusTest() throws EncryptedDocumentException, IOException
	{
		String CAMPAIGN_NAME = efuo.toReadDataFromExcelFile("Sheet1", 1, 0);
		String TARGET_SIZE = efuo.toReadDataFromExcelFile("Sheet1", 1, 1);
		String STATUS =  efuo.toReadDataFromExcelFile("Sheet1", 1, 2);
		
		HomePage hp=new HomePage(driver);
		hp.getCampaign().click();
		hp.getCreateCampaign().click();
		CreateCampaignPage ccp=new CreateCampaignPage(driver);
		ccp.getCampaignName().sendKeys(CAMPAIGN_NAME);
		ccp.getCampaignStatus().sendKeys(STATUS);
		ccp.getTargetSize().sendKeys(TARGET_SIZE);
		ccp.getCreateCampaignButton().click();			
		WebElement Toastmsg=hp.getToastmsg();
		wduo.waitForVisibilityOfWebElement(driver, Toastmsg);
		String msg=Toastmsg.getText();
		System.out.println(msg);
		Assert.assertEquals(msg,"Campaign "+CAMPAIGN_NAME+" Successfully Added");
	}
	@Test(groups = "integration")
	public void createCampaignWithExpectedDateTest() throws EncryptedDocumentException, IOException
	{
		String CAMPAIGN_NAME = efuo.toReadDataFromExcelFile("Sheet1", 1, 0);
		String TARGET_SIZE = efuo.toReadDataFromExcelFile("Sheet1", 1, 1);
		//homepage
		HomePage hp=new HomePage(driver);
		hp.getCampaign().click();
		hp.getCreateCampaign().click();
		//create campaign with expected date 
		CreateCampaignPage ccp=new CreateCampaignPage(driver);
		ccp.getCampaignName().sendKeys(CAMPAIGN_NAME);
		ccp.getTargetSize().sendKeys(TARGET_SIZE);
		ccp.getExpectedCloseDate().sendKeys(juo.toGetExpectedDate(30));
		ccp.getCreateCampaignButton().click();
	    //validation			
		WebElement Toastmsg=hp.getToastmsg();
		wduo.waitForVisibilityOfWebElement(driver,Toastmsg );
		String msg=Toastmsg.getText();
		System.out.println(msg);
		Assert.assertEquals(msg,"Campaign "+CAMPAIGN_NAME+" Successfully Added");
		
	}

}
