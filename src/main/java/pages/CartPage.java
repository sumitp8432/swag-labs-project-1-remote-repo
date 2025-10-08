package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    @FindBy(xpath="//button[@id='checkout']")
  	private WebElement checkoutButton;
   
    
    @FindBy(xpath="//div[@data-test='item-quantity']")
  	private WebElement cartQuantity;
   
    
    @FindBy(xpath="//a[@id='item_2_title_link']/div")
  	private WebElement productName;
    
    public void clickOnCheckoutButton() {
        checkoutButton.click();
    }

    public WebElement getCheckoutButton() {
        return checkoutButton;
    }

    public WebElement getCartQuantityElement() {
        return cartQuantity;
    }

    public WebElement getProductNameElement() {
        return productName;
    }
}
