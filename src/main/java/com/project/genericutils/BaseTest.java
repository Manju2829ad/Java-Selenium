package com.project.genericutils;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import pages.LoginPage;

public class BaseTest {

	
	private WebDriver driver;
	
	
    // 🔹 GLOBAL SETUP
    @BeforeSuite
    public void beforeSuite() {
        try {
            System.out.println("Loading config...");
            ConfigReader.getProperty("browser");

            System.out.println("Connecting to DB...");
            DBUtil.connectToDB();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 OPTIONAL (if you want per test config)
    
    
    @BeforeTest
    public void beforeTest() {
    	
    	try {
    		
    	
    	WebDriver driver = WebDriverFactory.createDriver(ConfigReader.getProperty("browser"));
    	
    	 driver.manage().window().maximize();
    	 
    	
    	} catch(Exception e) {
    		
    		e.printStackTrace();
    		
    	}
    	
    	  
    	
        System.out.println("Before Test Execution");
    }

    
    
    // 🔹 CLASS LEVEL SETUP (Page Objects, etc.)


    // 🔹 MAIN SETUP (RUNS BEFORE EVERY TEST)
    @BeforeMethod
    public void setUp() {

  try {
	  
       LoginPage login = new LoginPage();
       
        login.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));
        
        
    } 
      catch(Exception e) {
    	  
    	  
      }

    }
    
    
    // 🔹 CLEANUP AFTER EACH TEST
    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

        // Screenshot on failure
        if (ITestResult.FAILURE == result.getStatus()) {
            ScreenShotUtils.captureScreenShot(result.getName());
        }

        DriverManager.quitDriver();
    }

    // 🔹 AFTER CLASS
//    @AfterClass
//    public void afterClass() {
//        System.out.println("Cleaning class-level data");
//    }

    // 🔹 AFTER TEST
    @AfterTest
    public void afterTest() {
        System.out.println("After Test Execution");
    }

    // 🔹 GLOBAL CLEANUP
    @AfterSuite
    public void afterSuite() {
        System.out.println("Closing DB...");
        DBUtil.closeDB();
    }
}