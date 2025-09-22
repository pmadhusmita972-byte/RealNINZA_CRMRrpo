package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage
{
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(linkText="Campaigns")
	private WebElement Campaign;
	
	@FindBy(linkText="Products")
	private WebElement Product;
	
	@FindBy(xpath="//span[text()='Add Product']")
	private WebElement AddProduct;
	
	@FindBy(xpath="//span[text()='Create Campaign']")
	private WebElement CreateCampaign;
	
	@FindBy(xpath="//div[@class='user-icon']")
	private WebElement UserIcon;
	
	@FindBy(xpath="//div[text()='Logout ']")
	private WebElement Logout;
	
	@FindBy(xpath="//div[@role='alert']")
	private WebElement Toastmsg;

	public WebElement getCampaign() {
		return Campaign;
	}

	public WebElement getProduct() {
		return Product;
	}

	public WebElement getCreateCampaign() {
		return CreateCampaign;
	}
	
	public WebElement getAddProduct() {
		return AddProduct;
	}

	public WebElement getUserIcon() {
		return UserIcon;
	}

	public WebElement getLogout() {
		return Logout;
	}

	public WebElement getToastmsg() {
		return Toastmsg;
	}
	

}
