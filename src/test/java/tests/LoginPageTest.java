package tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.LoginPage;
import utils.ListenerClass;
import utils.RetryClass;
@Listeners(ListenerClass.class)

public class LoginPageTest extends BaseClass {
	
	@Test(retryAnalyzer=RetryClass.class, priority=1)
	public void loginPageTest() throws InterruptedException {
		//validate login page
		LoginPage login= new LoginPage(driver);
		String url=driver.getCurrentUrl();
		Assert.assertEquals(url, "https://www.saucedemo.com/");
		login.login();
		HomePage home= new HomePage(driver);
		home.logout();
        String title = driver.getTitle();
        Assert.assertEquals(title, "Swag Labs");

	}


}
