package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority 
{
	public class Program2
	{
		@Test(priority=0)
		public void CreateAccount()
		{
			Reporter.log("Account is created", true);
			
		}
		@Test(priority=1)
		public void UpdateAccount()
		{
			Reporter.log("Account is updated", true);
		}

		@Test(priority=2)
		public void DeleteAccount()
		{
			Reporter.log("Account is deleted", true);
		}
	}

}
