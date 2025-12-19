package TestScripts;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.DriverFactory;
import Base.base;
import Pages.LandingPage;

public class TC01_ValidateTitle extends base {

    LandingPage lp;
   


    @Test
    public void validateTitle() throws InterruptedException {
    	
        lp = new LandingPage();   // driver is already initialized in base @BeforeMethod
        lp.close1stPopup();
        lp.close2ndPopup();
        String title=lp.titleValidate();
        Assert.assertEquals(title, "MakeMyTrip - #1 Travel Website 50% OFF on Hotels, Flights & Holiday");
     
    }

    @Test
    public void validateTitleAgain() throws InterruptedException {
        lp = new LandingPage();
        lp.close1stPopup();
        lp.close2ndPopup();
        String title=lp.titleValidate();
        //System.out.println(driver.getTitle());

        Assert.assertEquals(title, 
            "MakeMyTrip - #1 Travel Website 50% OFF on Hotels, Flights & Holiday");
    }
}