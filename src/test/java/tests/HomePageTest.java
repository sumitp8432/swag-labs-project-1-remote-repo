package tests;



import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.LoginPage;
import utils.ListenerClass;
import utils.RetryClass;
@Listeners(ListenerClass.class)
public class HomePageTest extends BaseClass{

	@Test(retryAnalyzer=RetryClass.class,priority=3)
	public void verifyProduct() throws InterruptedException {
		LoginPage login= new LoginPage(driver);
		login.login();
		String url=driver.getCurrentUrl();
		Assert.assertEquals(url, "https://www.saucedemo.com/inventory.html");
		//validate home page
		HomePage home= new HomePage(driver);
		home.selectSortDropdown();
		String productNameText = home.getProductNameText();
		//validate product name
		Assert.assertEquals(productNameText,"Sauce Labs Onesie");
		home.selectProduct();
		String buttonText = home.getProductButtonText();
		Assert.assertEquals(buttonText,"Remove");
		String cartQuantityText = home.getCartQuantityText();
		//validate product quantity in cart symbol
		Assert.assertEquals(cartQuantityText,"1");
		home.clickOnCart();
		String url1=driver.getCurrentUrl();
		Assert.assertEquals(url1, "https://www.saucedemo.com/cart.html");
		home.logout();
        String title = driver.getTitle();
        Assert.assertEquals(title, "Swag Labs");
		


	}
	
	
}
