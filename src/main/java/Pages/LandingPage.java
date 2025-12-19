package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.DriverFactory;
import Base.base;

public class LandingPage  {

    private WebDriver driver; // instance driver

    // Constructor
    public LandingPage() {
        driver = DriverFactory.getDriver(); // assign driver from ThreadLocal
        PageFactory.initElements(driver, this);  // initialize @FindBy elements
    }

    @FindBy(xpath = "//img[@alt='minimize']")
    private WebElement popup1;

    @FindBy(xpath = "//span[@class='commonModal__close']")
    private WebElement popup2;

    public void close1stPopup() throws InterruptedException {
    	Thread.sleep(5000);
        popup1.click();
        driver.getTitle();
    }

    public void close2ndPopup() {
        popup2.click();
    }

    public String titleValidate() {
        return driver.getTitle(); // now driver is initialized
    }
}
