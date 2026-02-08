package easyCalc.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import easyCalc.Pages.LoginEasyCal;
import library.Reusability;
import utility.Helper;

public class VerifyLogin {

	public WebDriver driver;
	@Test
	public void CheckValidUser() {
		WebDriver driver = Helper.startBrowser("Chrome", "https://www.login.hiox.com/login?referrer=easycalculation.com");
		Reusability.capturedScreenshot(driver, "1. login to Easy CalC Application");
		
		LoginEasyCal loginPageEasyCal = PageFactory.initElements(driver, LoginEasyCal.class);
		loginPageEasyCal.login_EasyCal("9696884367", "anjali@123");
		Reusability.capturedScreenshot(driver, "2. logout of Application");
	}
	
}

