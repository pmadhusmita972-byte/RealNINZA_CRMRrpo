package testNG;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataProvider 
{
	@DataProvider
	public Object[][] loginDetails()
	{
	Object[][] obj=new Object[3][2];
	
	obj[0][0]="Madhusmita";
	obj[0][1]="Madhusmita123";
	
	obj[1][0]="Abhisek";
	obj[1][1]="Abhisek123";
	
	obj[2][0]="Bunty";
	obj[2][1]="Bunty123";
	
	return obj;
	}
	@Test(dataProvider="loginDetails")
	public void login(String username,String password)
	{
		System.out.println(username+"--"+password);
	}

}

