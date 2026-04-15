package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.MyaccountPage;
import pageObjects.loginPage;
import testBase.BaseClass;

public class TC_LoginTest extends BaseClass {

	@Test(groups = {"Sanity","Master"})
	public void verify_login() {

		logger.info("***Starting login test***");
		try {
			// Home page
			// create object for home page
			HomePage hp = new HomePage(driver);
			hp.clickMyaccount();
			hp.clicklogin();

			// loginpage
			logger.info("Starting Login");
			loginPage lp = new loginPage(driver);
			lp.setEmail(p.getProperty("email"));
			lp.setPassword(p.getProperty("password"));
			lp.clicklogin();

			// Myaccount validation
			logger.info("Validating the message");
			MyaccountPage macc = new MyaccountPage(driver);
			boolean targetPage = macc.isMyaccountExist();
			Assert.assertEquals(targetPage, true, "Login Failed");

			logger.info("Login Finished");
		} catch (Exception e) {
			Assert.fail();
		}

	}
   

}
