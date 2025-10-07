package pages;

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
    }
    
    public LoginPage(WebDriver driver){
    	this.driver=driver;
    	PageFactory.initElements(driver, this);
    }
	
}
