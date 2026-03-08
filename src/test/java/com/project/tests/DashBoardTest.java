package com.project.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.project.genericutils.ConfigReader;
import com.project.genericutils.DriverManager;
import com.project.genericutils.WebDriverFactory;

import dataproviders.DashboardDataProvider;
import dataproviders.LoginDataProvider;
import pages.DashBoard;
import pages.LoginPage;

public class DashBoardTest {

	
	
	@BeforeMethod
	public void setUp() {
		
		WebDriver driver = WebDriverFactory.createDriver(ConfigReader.get("browser"));
		
		DriverManager.setDriver(driver);
		
		
		driver.manage().window().maximize();
		
		DriverManager.getDriver().get(ConfigReader.get("base.url"));
		
		//Login 
		
		LoginPage loginPage = new LoginPage();
		
	         loginPage.login("rmgyantra", "rmgy@9999") ;
	}
	
	
	
	@Test(enabled=false ,dataProvider  = "dashboardData",
			dataProviderClass= DashboardDataProvider.class)
public   void dashboardTest(String tcID,String username,String expected) throws InterruptedException {
	
	System.out.println("Executing : "+tcID);
	
	 Thread.sleep(2000);
	
	 DashBoard dashboardPage = new DashBoard();
	 
	 Thread.sleep(2000);
	     dashboardPage.hoverOnUserIcon();
	     WebElement  usernameElement =    dashboardPage.getUsername();
	
	     //  Assert.assertEquals(username, usernameElement.getText(),"Username mismatch");
	     
	     
	     if(expected.equalsIgnoreCase("success")) {
	      
	    	 Assert.assertEquals(username, usernameElement.getText(),"Username mismatch");
	    	 
	     } else  if (expected.equalsIgnoreCase("failure")) {
	    	 Assert.assertNotEquals(username, usernameElement.getText(),"Username should not match");
	     }
	     
	      
	      dashboardPage.logout();
}
	
	
	@Test
	public void logoutTest() throws InterruptedException {
		
//		Thread.sleep(5000);
		System.out.println("Inside the Logout test");
		DashBoard dashboardPage = new DashBoard();
		
//		dashboardPage.hoverOnUserIcon();
		 
		dashboardPage.logout();
		
		Thread.sleep(2000);
		
        System.out.println("??: " + dashboardPage.isCampaignPage());
		 Assert.assertFalse(dashboardPage.isCampaignPage(),"Logout failed - Login page  displayed");
		 
		 Thread.sleep(2000);
	}
	
	
	
	@AfterMethod
	public void tearDown() {
		
		DriverManager.quitDriver();
	}
	
}

