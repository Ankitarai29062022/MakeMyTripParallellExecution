package Base;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	
	// ThreadLocal ensures one WebDriver per thread
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
  //  public static Properties config;
	//public static WebDriver driver;
	

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void setDriver(String browser) {
        WebDriver dDriver;

        switch (browser.toLowerCase()) {
            case "chrome":
               
                dDriver = new ChromeDriver();
                break;
            case "firefox":
                
                dDriver = new FirefoxDriver();
                break;
            case "edge":
               // WebDriverManager.edgedriver().setup();
                dDriver = new EdgeDriver();
                break;
            default:
                throw new IllegalArgumentException("Browser not supported: " + browser);
        }

        driver.set(dDriver);
    }

    public static void quitDriver() {
        WebDriver dDriver = driver.get();
        if (dDriver != null) {
        	dDriver.quit();
            driver.remove(); // cleanup
        }
    }
}