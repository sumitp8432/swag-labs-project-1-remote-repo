package tests;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.DataDrivenClass;
import utils.ListenerClass;
import utils.RetryClass;
@Listeners(ListenerClass.class)

public class LoginPageTest extends BaseClass {
	
	@Test(retryAnalyzer=RetryClass.class, priority=1)
	public void loginPageTest() throws InterruptedException {
	    // Step 1: Read Excel and populate username/password
	    try {
			DataDrivenClass.readExcelData();
		} catch (EncryptedDocumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    // Step 2: Use the values
	    String un = DataDrivenClass.username;
	    String pw = DataDrivenClass.password;
		System.out.println(un);
		System.out.println(pw);
		LoginPage login= new LoginPage(driver);
		login.login(un,pw);
		String url=driver.getCurrentUrl();
		Assert.assertEquals(url, "https://www.saucedemo.com/inventory.html");
	}


}
