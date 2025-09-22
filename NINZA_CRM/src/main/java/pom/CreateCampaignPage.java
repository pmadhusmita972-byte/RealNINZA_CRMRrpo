package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignPage
{
	public CreateCampaignPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@name='campaignName']")
	private WebElement CampaignName;
	
	@FindBy(xpath="//input[@name='campaignStatus']")
	private WebElement campaignStatus;
	
	@FindBy(xpath="//input[@name='targetSize']")
	private WebElement targetSize;
	
	@FindBy(xpath="//input[@name='expectedCloseDate']")
	private WebElement expectedCloseDate;
	
	@FindBy(xpath="//button[text()='Create Campaign']")
	private WebElement CreateCampaignButton;

	public WebElement getCampaignName() {
		return CampaignName;
	}

	public WebElement getCampaignStatus() {
		return campaignStatus;
	}

	public WebElement getTargetSize() {
		return targetSize;
	}

	public WebElement getExpectedCloseDate() {
		return expectedCloseDate;
	}

	public WebElement getCreateCampaignButton() {
		return CreateCampaignButton;
	}
	

	
	
}
