package TestScripts;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import org.testng.annotations.Test;

import Base.DriverFactory;
import Base.base;
import Pages.LandingPage;



public class TC01_ValidateTitle2 extends base {

	LandingPage lp;
	
 
	
	@Test
	 public void validateTitle() throws InterruptedException {
	 lp=new LandingPage();
     lp.close1stPopup();
     lp.close2ndPopup();
     String title=lp.titleValidate();
     Assert.assertEquals(title, "MakeMyTrip - #1 Travel Website 50% OFF on Hotels, Flights & Holiday");
 
 
		
	}
	
	
	

}
