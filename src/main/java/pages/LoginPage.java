package pages;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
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
    
	public static String userName;
	public static String passWord;
	public static void readExcelData() throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		FileInputStream fs= new FileInputStream("D:\\workspace\\swag-labs-project-1\\excel-file\\data.xlsx");
		Workbook sheet=WorkbookFactory.create(fs);
		Sheet data= sheet.getSheet("login");
		Row r=data.getRow(1);
		Cell c=r.getCell(0);
		userName=c.getStringCellValue();
		System.out.println(userName);
		passWord=sheet.getSheet("login").getRow(1).getCell(1).getStringCellValue();
		System.out.println(passWord);

	}
 
    public void login(){
    	try {
			readExcelData();
		} catch (EncryptedDocumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        username.sendKeys(userName);
        this.password.sendKeys(passWord);
        loginButton.click();
    }

    
    public LoginPage(WebDriver driver){
    	this.driver=driver;
    	PageFactory.initElements(driver, this);
    }
	
}
