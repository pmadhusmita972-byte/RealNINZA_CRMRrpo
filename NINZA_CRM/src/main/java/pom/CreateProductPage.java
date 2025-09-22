package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateProductPage 
{
	public CreateProductPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@name='productName']")
	private WebElement ProductName;
	
	@FindBy(xpath="//select[@name='productCategory']")
	private WebElement productCategory;
	
	@FindBy(xpath="//input[@name='quantity']")
	private WebElement Quantity;
	
	@FindBy(xpath="//input[@name='price']")
	private WebElement Price;
	
	@FindBy(xpath="//select[@name='vendorId']")
	private WebElement vendor;
	
	@FindBy(xpath="//button[text()='Add']")
	private WebElement AddProductButton;

	public WebElement getProductName() {
		return ProductName;
	}

	public WebElement getProductCategory() {
		return productCategory;
	}

	public WebElement getQuantity() {
		return Quantity;
	}

	public WebElement getPrice() {
		return Price;
	}

	public WebElement getVendor() {
		return vendor;
	}

	public WebElement getAddProductButton() {
		return AddProductButton;
	}

}
