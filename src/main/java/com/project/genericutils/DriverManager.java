package com.project.genericutils;

import org.openqa.selenium.WebDriver;

public class DriverManager {

	private DriverManager() {
		
		
	}
	
	//ThreadLocal is a class in Java that provides thread-local variables. Each thread that accesses a thread-local variable has its own, independently initialized copy of the variable. This is particularly useful in scenarios like Selenium WebDriver, where you want to ensure that each thread (or test) has its own instance of WebDriver to avoid conflicts and ensure thread safety.
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	
	
	public static void setDriver(WebDriver driverRef) {
		
		driver.set(driverRef);
		
	}
	
	
	
	 public static WebDriver getDriver() {
		 
		 return driver.get();
	 }
	 
	 // Quit and remove the driver 
	 
	 public static void quitDriver() {
		 
		 if(driver.get()!=null) {
			 
			 driver.get().quit();
			 
			 driver.remove();
			 
		 }
	 }
	 
	
	
}
