package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Program2
{
	@Test
	public void CreateAccount()
	{
		Reporter.log("Account is created", true);
		
	}
	@Test
	public void UpdateAccount()
	{
		Reporter.log("Account is updated", true);
	}

	@Test
	public void DeleteAccount()
	{
		Reporter.log("Account is deleted", true);
	}


}
