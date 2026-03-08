package com.project.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.project.genericutils.ConfigReader;
import com.project.genericutils.DriverManager;
import com.project.genericutils.JavaUtility;
import com.project.genericutils.WebDriverFactory;

import dataproviders.CreateCampaignDataProviderClass;
import pages.CreateCampaignPage;
import pages.DashBoard;
import pages.LoginPage;
import pojo.CreateCampaign;

public class CreateCampaignTest {

	
	@BeforeMethod()
	 public void setUp() {
		
		System.out.println("Inside the setUp method ");
		WebDriver driver =  WebDriverFactory.createDriver(ConfigReader.get("browser"));
		
		
		      DriverManager.setDriver(driver);
		      
		      driver.manage().window().maximize();
		      
		      DriverManager.getDriver().get(ConfigReader.get("base.url"));
		      
		      
		      // Login 
		      
		      LoginPage loginPage = new LoginPage();
		      
		      loginPage.login("rmgyantra","rmgy@9999");
     
	}
	
	
//	
//	@Test(dataProvider = "createCampaign",
//			dataProviderClass = CreateCampaignDataProviderClass.class)
//	public void createCampagin(CreateCampaign data) throws InterruptedException {
//		
//		System.out.println("Executing Test case "+data.getTcID());
//		
//
//		 // convert the days into real date 
//		 
//		 int days = (int) Double.parseDouble(data.getExpectedDate());
//		 
//		 String actualCloseDate= JavaUtility.getFutureDate(days);
//		 
// DashBoard dashboard = new DashBoard();
// 
// 
//		 
//		 Thread.sleep(2000);
//		                dashboard.getCreateCampaign().click();
//
//		       		 CreateCampaignPage createCampaignPage= new  CreateCampaignPage();		                
//		 
//		 createCampaignPage.enterCampaignName(data.getCampaignName());
//		 
//		 
//		 createCampaignPage.enterCampaignStatus(data.getCampaignStatus());
//		 createCampaignPage.enterTargetSize(data.getTargetSize());
//		 createCampaignPage.enterExpectedDate(actualCloseDate);
//		 createCampaignPage.enterTargetAudience(data.getTargetAudience());
//		 Thread.sleep(2000);
//		 createCampaignPage.enterDescription(data.getDescription());
//		 
//		 createCampaignPage.clickSubmit();
//		 
//		 
//		
//		 
//		String toastMesage = dashboard.getToastMessage();
//		 
//		 
//		 Assert.assertTrue(toastMesage.equalsIgnoreCase(data.getExpectedResult()));
//		 
//		 
//	}
//	
	
	
	
	@Test(dataProvider = "createCampaign",
		      dataProviderClass = CreateCampaignDataProviderClass.class)
		public void createCampagin(CreateCampaign data) throws InterruptedException {

		    System.out.println("Executing Test case " + data.getTcID());

		    Thread.sleep(2000);
		    DashBoard dashboard = new DashBoard();

		    // Click Create Campaign
		    dashboard.getCreateCampaign().click();

		    // NOW create page object AFTER navigation
		    CreateCampaignPage createCampaignPage = new CreateCampaignPage();

		    // Wait for page to load (VERY IMPORTANT)
		    createCampaignPage.waitForPageToLoad();

		    
		    // Convert Excel days into real date
		    int days = (int) Double.parseDouble(data.getExpectedDate());
		    String actualCloseDate = JavaUtility.getFutureDate(days);

		    // Fill form
		    createCampaignPage.enterCampaignName(data.getCampaignName());
		    createCampaignPage.enterCampaignStatus(data.getCampaignStatus());
		    String targetSize = String.valueOf((int) Double.parseDouble(data.getTargetSize()));

		    createCampaignPage.enterTargetSize(targetSize);
		    createCampaignPage.enterExpectedDate(actualCloseDate);
		    createCampaignPage.enterTargetAudience(data.getTargetAudience());
		    createCampaignPage.enterDescription(data.getDescription());

		    createCampaignPage.clickSubmit();

		    // Validate toast
		     String toastMessage = dashboard.getToastMessage();
		     
		     System.out.println(toastMessage);
		        Assert.assertTrue(toastMessage.contains("Added"));
		}
	
	
	
	
	@AfterMethod
	public void logout() throws InterruptedException {
		
		Thread.sleep(1000);
		DriverManager.quitDriver();
	}
	
	
}
