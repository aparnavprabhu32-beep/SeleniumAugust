package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.LoginPage;

public class LoginTest extends BaseClass{

	@Test(priority = 3)
	public void loginTest()
	{
		ob.setValue("appu@gmail.com", "appu@123");
		ob.loginClick();
	}
	
	@Test(priority = 2)
	public void titleVerificationTest()
	{
		String actualtitle=ob.titleVerification();	
		Assert.assertEquals(actualtitle, "Facebook","Title Mismatch");
	}
	
	@Test(priority = 1)
	public void logoTest()
	{
		boolean logo=ob.logoDisplay();
		Assert.assertTrue(logo,"not displayed");
	}
}
