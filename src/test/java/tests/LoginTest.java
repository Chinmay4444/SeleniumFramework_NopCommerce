package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.ExtentReportManager;

public class LoginTest extends BaseTest{
	
	@Test
	public void testvalidlogin()
	{
		test=ExtentReportManager.CreateTest("Log in test........");
		LoginPage login=new LoginPage(driver);
		
		test.info("Adding username and password");
		login.enterusername("admin@yourstore.com");
		login.enterpassword("admin");
		
		test.info("Clicking on log in button");
		login.clickLoginButton();
		test.pass("Log in successfull");
	}
}
