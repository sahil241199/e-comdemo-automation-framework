package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BasePage {    //This is a base class for all your page classes (like LoginPage, HomePage, etc.)

	WebDriver driver;
 //Constructor 
	public BasePage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

} 
 