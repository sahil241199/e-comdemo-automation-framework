package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.MyaccountPage;
import pageObjects.loginPage;
import testBase.BaseClass;
import utilties.DataproviderFromExcel;

public class TC_LoginDDT extends BaseClass {

    @Test(dataProvider = "LoginData", dataProviderClass = DataproviderFromExcel.class)
    public void verify_loginDDT(String email, String password, String expectedResult) {

        logger.info("**** Starting Login DDT Test ****");

        try {
            // Navigate to Login Page
            HomePage hp = new HomePage(driver);
            hp.clickMyaccount();
            hp.clicklogin();
            logger.info("Navigated to Login Page");

            // Perform Login
            loginPage lp = new loginPage(driver);
            lp.setEmail(email);
            lp.setPassword(password);
            lp.clicklogin();
            logger.info("Attempted login with Email: " + email);

            // Verify Login Result
            MyaccountPage myAccountPage = new MyaccountPage(driver);
            boolean isAccountVisible = myAccountPage.isMyaccountExist();
            logger.info("Validating My Account Page presence");

            if (expectedResult.equalsIgnoreCase("Valid")) {
                if (isAccountVisible) {
                    myAccountPage.clickLogout();
                    Assert.assertTrue(true, "Valid login successful");
                } else {
                    Assert.fail("Valid login failed for Email: " + email);
                }
            } 
            else if (expectedResult.equalsIgnoreCase("Invalid")) {
                if (isAccountVisible) {
                    myAccountPage.clickLogout();
                    Assert.fail("Invalid login succeeded for Email: " + email);
                } else {
                    Assert.assertTrue(true, "Invalid login correctly blocked");
                }
            }

        } catch (Exception e) {
            logger.error("Exception occurred during login test for Email: " + email, e);
            e.printStackTrace();  // This will print the full stack trace in the console
            Assert.fail("Test execution failed due to exception: " + e.getMessage());
        }


        logger.info("**** Login DDT Test Finished ****");
    }
}
