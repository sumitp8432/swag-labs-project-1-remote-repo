package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {
    WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    @FindBy(xpath="//input[@id='first-name']")
  	private WebElement firstName;
   
    @FindBy(xpath="//input[@id='last-name']")
  	private WebElement lastName;
   
    @FindBy(xpath="//input[@id='postal-code']")
  	private WebElement postalCode;
    
    @FindBy(xpath="//input[@id='continue']")
  	private WebElement continueButton;
    
    public void enterFirstName() {
    	firstName.sendKeys("standard");
    }

    public void enterlastName() {
         lastName.sendKeys("user");
    }
    
    public void enterPostalCode() {
    	postalCode.sendKeys("123456");
   }
    public void clickOnContinueButton() {
    	continueButton.click();
   }
    

    public WebElement getContinueButton() {
        return continueButton;
    }

}
