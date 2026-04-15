package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistration;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC_AccountRegistrationTest extends BaseClass {

	@Test(groups = {"Regression","Master"})
	public void verify_account_registration() {
		
		
		logger.info("****TC_AccountRegistrationTest*****");

		// Create a object to use the methods created in pom
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		logger.info("Clicked on my account link");

		hp.clickRegister();
		logger.info("Clicked on Register link");


		AccountRegistration regpage = new AccountRegistration(driver);
		logger.info("Providing all the details");

		regpage.setFirstName(randomString().toUpperCase());
		regpage.setLastName(randomString().toUpperCase());
		regpage.setEmail("user" + randomAlphaNumeric() + "@gmail.com");

		regpage.setTelephone(randomNumber());

		String Password = randomAlphaNumeric();// storing the value of password in a variable
		regpage.setPassword(Password);// if we use alpha numeric in both password actions it will generate two
										// different strings
		regpage.setConfirm(Password);
		regpage.setPrivacyPolicy();
		regpage.setContinue();
		
		
		logger.info("Validating the success message");
		String cnfmsg = regpage.getConfirmation();

		Assert.assertEquals(cnfmsg, "Your Account Has Been Created!", "Account registration failed.");
		
		logger.info("Test finished"); 


	}

}
