package tests;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.CartPage;
import pages.CheckoutPage;
import pages.HomePage;
import pages.LoginPage;
import utils.RetryClass;

public class CheckoutPageTest extends BaseClass{

	@Test(retryAnalyzer=RetryClass.class,priority=3)
	public void verifyCheckoutPage() throws InterruptedException {
		LoginPage login= new LoginPage(driver);
		login.login();
		HomePage home= new HomePage(driver);
		home.selectSortDropdown();
		home.selectProduct();
		home.clickOnCart();
		CartPage cp= new CartPage(driver);
		cp.clickOnCheckoutButton();
		//validate cart page
		String url=driver.getCurrentUrl();
		Assert.assertEquals(url, "https://www.saucedemo.com/checkout-step-one.html");
		CheckoutPage ck= new CheckoutPage(driver);
		ck.enterFirstName();
		ck.enterlastName();
		ck.enterPostalCode();
		WebElement getContinueButton= ck.getContinueButton();
		Assert.assertTrue(getContinueButton.isEnabled());
		Assert.assertTrue(getContinueButton.isDisplayed());
		ck.clickOnContinueButton();
		home.logout();
	    String title = driver.getTitle();
	    Assert.assertEquals(title, "Swag Labs");
}
}
