package pages;

import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
WebDriver driver;
    @FindBy(css="#user-name")
	private WebElement username;

    @FindBy(css="#password")
  	private WebElement password;
    
    @FindBy(css="#login-button")
  	private WebElement loginButton;

    public void login(String userName, String password) throws InterruptedException {
        username.sendKeys(userName);
        this.password.sendKeys(password);
        loginButton.click();
        Thread.sleep(3000);
        // Optional: Handle popup if Chrome still shows it
        try {
            Thread.sleep(4000); // Wait for possible popup
            Robot r = new Robot();
            r.keyPress(KeyEvent.VK_ENTER);
            r.keyRelease(KeyEvent.VK_ENTER);
        } catch (Exception e) {
            System.out.println("No popup or Robot error: " + e.getMessage());
        }
        
        Thread.sleep(3000);
    }
    
    public LoginPage(WebDriver driver){
    	this.driver=driver;
    	PageFactory.initElements(driver, this);
    }
	
}
