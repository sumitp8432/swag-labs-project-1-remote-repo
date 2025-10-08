package tests;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.CartPage;
import pages.HomePage;
import pages.LoginPage;
import utils.RetryClass;

public class CartPageTest extends BaseClass{

		@Test(retryAnalyzer=RetryClass.class,priority=3)
		public void verifyCartPage() throws InterruptedException {
			LoginPage login= new LoginPage(driver);
			login.login();
			HomePage home= new HomePage(driver);
			home.selectSortDropdown();
			home.selectProduct();
			home.clickOnCart();
			String url=driver.getCurrentUrl();
			Assert.assertEquals(url, "https://www.saucedemo.com/cart.html");
			//validate cart page
			CartPage cp= new CartPage(driver);
			//validate visibility of product name and quantity
			WebElement getProductNameElement = cp.getProductNameElement();
			Assert.assertTrue(getProductNameElement.isDisplayed());
			WebElement getCartQuantityElement = cp.getCartQuantityElement();
			Assert.assertTrue(getCartQuantityElement.isDisplayed());
			WebElement getCheckoutButton = cp.getCheckoutButton();
			Assert.assertTrue(getCheckoutButton.isEnabled());
			Assert.assertTrue(getCheckoutButton.isDisplayed());
			cp.clickOnCheckoutButton();
			home.logout();
	        String title = driver.getTitle();
	        Assert.assertEquals(title, "Swag Labs");
			


		}


}
