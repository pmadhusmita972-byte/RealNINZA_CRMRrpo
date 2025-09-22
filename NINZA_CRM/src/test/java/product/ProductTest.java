package product;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import config.BaseClass;
import pom.CreateProductPage;
import pom.HomePage;

@Listeners(listenerUtility.ListenerImplementation.class)
public class ProductTest extends BaseClass
{
	@Test
	public void createProductTest() throws EncryptedDocumentException, IOException 
	{
		String PRODUCT_NAME = efuo.toReadDataFromExcelFile("Sheet3", 1, 0);
		String DROPDOWN1 = efuo.toReadDataFromExcelFile("Sheet3", 1, 1);
		String QUANTITY = efuo.toReadDataFromExcelFile("Sheet3", 1, 2);
		String PRICE = efuo.toReadDataFromExcelFile("Sheet3", 1, 3);
		String DROPDOWN2 = efuo.toReadDataFromExcelFile("Sheet3", 1, 4);
		String productname = PRODUCT_NAME+juo.getRandom();
		
		HomePage hp=new HomePage(driver);
		hp.getProduct().click();
		hp.getAddProduct().click();
		CreateProductPage cpp=new CreateProductPage(driver);
		cpp.getProductName().sendKeys(productname);
		WebElement element =cpp.getProductCategory();
		wduo.select(element, DROPDOWN1);
		WebElement element2 = cpp.getQuantity();
		element2.clear();
		element2.sendKeys(QUANTITY);
		WebElement element3 = cpp.getPrice();
		element3.clear();
		element3.sendKeys(PRICE);
		WebElement element4 =cpp.getVendor();
		wduo.select(element4, DROPDOWN2);
		cpp.getAddProductButton().click();
		//validation
		WebElement Toastmsg=hp.getToastmsg();
		wduo.waitForVisibilityOfWebElement(driver, Toastmsg);
		String msg=Toastmsg.getText();
		System.out.println(msg);
		Assert.assertEquals(msg,"Product "+productname+" Successfully Added");
	}
		
}
