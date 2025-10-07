package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePage {
    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath="//button[@id='react-burger-menu-btn']")
  	private WebElement hamburgerMenu;
    
    @FindBy(xpath="//a[@id='logout_sidebar_link']")
  	private WebElement logoutButton;
    
    @FindBy(className="product_sort_container")
  	private WebElement sortDropdown;
    
    @FindBy(xpath="//div[text()='Sauce Labs Onesie']/ancestor::div[@class='inventory_item_label']/following-sibling::div/child::button")
  	private WebElement product1;
   
    
    @FindBy(xpath="//span[@data-test='shopping-cart-badge']")
  	private WebElement cartQuantity;
   
    
    @FindBy(xpath="//a[@id='item_2_title_link']/div")
  	private WebElement productName;
   

    public void logout() {
        hamburgerMenu.click();
        logoutButton.click();

    }
    
    public void selectProduct() {
    	product1.click();
    	
    }
    
    public void handleAlert() {
    	driver.switchTo().alert().accept();
    	
    }
    
    public String getProductButtonText() {
        return product1.getText();
    }

    public String getCartQuantityText() {
        return cartQuantity.getText();
    }

    public String getProductNameText() {
        return productName.getText();
    }
    
    public void selectSortDropdown() {
    	Select s= new Select(sortDropdown);
    	s.selectByVisibleText("Price (low to high)");
    }

	
}
