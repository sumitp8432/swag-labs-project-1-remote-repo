package tests;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.BeforeClass;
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
		LoginPage login= new LoginPage(driver);
		login.login("standard_user", "secret_sauce");
		String url=driver.getCurrentUrl();
		Assert.assertEquals(url, "https://www.saucedemo.com/inventory.html");
	}


}
