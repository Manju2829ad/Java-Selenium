package com.project.genericutils;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenShotUtils {
	
public static String  captureScreenShot(String testName) {
	
	try {
		
		WebDriver driver = DriverManager.getDriver();
		
	    // 🔴 VERY IMPORTANT CHECK
        if (driver == null) {
            System.out.println("Driver is null. Screenshot not captured.");
            return null;
        }
        
        
		File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		
		String filePath =  System.getProperty("user.dir") +"/screenshots/"+testName+"_"+timeStamp +".png";
		
		File dest= new File(filePath);
		
		 dest.getParentFile().mkdirs();
		 
		 Files.copy(src.toPath(),dest.toPath(),StandardCopyOption.REPLACE_EXISTING);
		 
		 return filePath;
		
	} catch(Exception e) {
		e.printStackTrace();
		return null;
	}
	
	
}
	
}
