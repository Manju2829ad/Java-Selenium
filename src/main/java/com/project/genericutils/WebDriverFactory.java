package com.project.genericutils;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebDriverFactory {

	
	
	private WebDriverFactory() {
		
	}
	
	
	 public static WebDriver createDriver(String browser) {
		 
		 WebDriver driver ;
		 
		 switch(browser.toLowerCase()) {
		 
		 
		 case "chrome" :
			 ChromeOptions options = new ChromeOptions();
	            Map<String, Object> prefs = new HashMap<>();
	            prefs.put("profile.password_manager_leak_detection", false);
	            options.setExperimentalOption("prefs", prefs);

			 WebDriverManager.chromedriver().setup();
			 driver = new ChromeDriver(options);
			 break;
			 
		 case "firefox" :
			 WebDriverManager.firefoxdriver().setup();
			 driver = new FirefoxDriver();
			 break;
			 
		 case "edge " :
			 WebDriverManager.edgedriver().setup();
			 driver= new EdgeDriver();
			 break;
			 
			 default : 
				 throw new RuntimeException("Invalid browser name"+browser);
				 
		 } 
		 
		 return driver;
		 
	 }
}
