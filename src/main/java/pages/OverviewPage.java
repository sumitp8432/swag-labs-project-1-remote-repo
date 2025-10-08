package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OverviewPage {
    WebDriver driver;

    public OverviewPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    @FindBy(xpath="//button[@id='finish']")
  	private WebElement finishButton;
   
    
    @FindBy(xpath="//div[@data-test='item-quantity']")
  	private WebElement cartQuantity;
   
    
    @FindBy(xpath="//a[@id='item_2_title_link']/div")
  	private WebElement productName;
    
    @FindBy(xpath="//div[@data-test='inventory-item-price']")
  	private WebElement price;
    
    @FindBy(xpath="//h2[@data-test='complete-header']")
  	private WebElement completeOrder;
    
    
    public void clickOnFinishButton() {
    	finishButton.click();
    }

    public WebElement getFinishButton() {
        return finishButton;
    }

    public WebElement getCartQuantityElement() {
        return cartQuantity;
    }

    public WebElement getProductNameElement() {
        return productName;
    }
    
    public WebElement getPrice() {
        return price;
    }
    
    public WebElement getCompleteOrder() {
        return completeOrder;
    }

}
