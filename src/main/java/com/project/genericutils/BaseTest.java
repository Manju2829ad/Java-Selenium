package com.project.genericutils;



import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

      
	
	@BeforeMethod
	public void setUp() {
	
		WebDriver driver = WebDriverFactory.createDriver(ConfigReader.get("browser"));
		
		
		
		DriverManager.setDriver(driver);
		
		driver.manage().window().maximize();
		
		DriverManager.getDriver().get(ConfigReader.get("base.url"));
		
		
		
	}
	
	 @AfterMethod(alwaysRun = true)
	    public void tearDown(ITestResult result) {

	        // 🔥 TAKE SCREENSHOT BEFORE QUITTING DRIVER
	        if (ITestResult.FAILURE == result.getStatus()) {
	            ScreenShotUtils.captureScreenShot(result.getName());
	        }

	        DriverManager.quitDriver();
	    }
	 
}
