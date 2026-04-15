package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistration extends BasePage {   //class decleration

	public AccountRegistration(WebDriver driver) {    //contructor created
		super(driver);

	}

	// Locators of the register page

	@FindBy(xpath = "//input[@id='input-firstname']")
	WebElement txtFirstname;

	@FindBy(xpath = "//input[@id='input-lastname']")
	WebElement txtLastname;

	@FindBy(xpath = "//input[@id='input-email']")
	WebElement txtEmail;

	@FindBy(xpath = "//input[@id='input-telephone']")
	WebElement txtNumber;

	@FindBy(xpath = "//input[@id='input-password']")
	WebElement txtPassword;

	@FindBy(xpath = "//input[@id='input-confirm']")
	WebElement txtConfirmPassword;

	@FindBy(xpath = "//input[@value='0']")
	WebElement rdbtnNo;

	@FindBy(xpath = "//input[@name='agree']")
	WebElement chkPolicy;

	@FindBy(xpath = "//input[@value='Continue']")
	WebElement btnContinue;

	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgConfirmation;

	// Actions

	public void setFirstName(String fname) {

		txtFirstname.sendKeys(fname);
	}

	public void setLastName(String lname) {

		txtLastname.sendKeys(lname);
	}

	public void setEmail(String email) {

		txtEmail.sendKeys(email);
	}

	public void setTelephone(String phone) {

		txtNumber.sendKeys(phone);
	}

	public void setPassword(String pwd) {

		txtPassword.sendKeys(pwd);
	}

	public void setConfirm(String pwd) {

		txtConfirmPassword.sendKeys(pwd); // password and confirm password shoulb be same
	}

	public void setPrivacyPolicy() {

		chkPolicy.click();

	}

	public void setContinue() {

		btnContinue.click();
	}

	public String getConfirmation() {
		try {

			return (msgConfirmation.getText());

		} catch (Exception e) {

			return (e.getMessage());
		}

	}

} 
