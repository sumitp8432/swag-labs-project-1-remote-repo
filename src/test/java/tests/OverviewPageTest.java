package tests;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.CartPage;
import pages.CheckoutPage;
import pages.HomePage;
import pages.LoginPage;
import pages.OverviewPage;
import utils.RetryClass;

public class OverviewPageTest extends BaseClass{

	@Test(retryAnalyzer=RetryClass.class,priority=3)
	public void verifyOverviewPage() throws InterruptedException {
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
		//validate Overview page
		String url2=driver.getCurrentUrl();
		Assert.assertEquals(url2, "https://www.saucedemo.com/checkout-step-two.html");
		OverviewPage op= new OverviewPage(driver);
		//validate visibility of product name and quantity
		WebElement getProductNameElement = op.getProductNameElement();
		Assert.assertTrue(getProductNameElement.isDisplayed());
		WebElement getCartQuantityElement = op.getCartQuantityElement();
		Assert.assertTrue(getCartQuantityElement.isDisplayed());
		WebElement getPrice = op.getPrice();
		Assert.assertTrue(getPrice.isDisplayed());
		WebElement getCheckoutButton = op.getFinishButton();
		Assert.assertTrue(getCheckoutButton.isEnabled());
		Assert.assertTrue(getCheckoutButton.isDisplayed());
		op.clickOnFinishButton();
        String url3 = driver.getCurrentUrl();
        Assert.assertEquals(url3, "https://www.saucedemo.com/checkout-complete.html");
		WebElement getCompleteOrder = op.getCompleteOrder();
		Assert.assertTrue(getCompleteOrder.isDisplayed());
		home.logout();
        String title = driver.getTitle();
        Assert.assertEquals(title, "Swag Labs");
}
}
