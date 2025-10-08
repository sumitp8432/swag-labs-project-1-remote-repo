package tests;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass {
    public static WebDriver driver;

    @BeforeMethod
    public void launchBrowser() throws InterruptedException {
    	Map<String, Object> chromePrefs = new HashMap<>();
    	chromePrefs.put("profile.password_manager_leak_detection", false); // <======== This is the important one
    	ChromeOptions chromeOptions = new ChromeOptions();
    	chromeOptions.setExperimentalOption("prefs", chromePrefs);
    	//chromeOptions.addArguments("--headless");
        driver = new ChromeDriver(chromeOptions);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

    }

    @AfterMethod
    public void closeBrowser() {
            driver.quit();
            
        }
    }
