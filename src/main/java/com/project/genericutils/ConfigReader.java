package com.project.genericutils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

	private static Properties prop = new Properties();
          
	
	
	 static {
		 
		 try {
			 
			 
			 InputStream  iS = ConfigReader.class.getClassLoader().getResourceAsStream("config.prroperties");
			 
			  prop.load(iS);
		 } catch(Exception e) {
			 
			 throw new RuntimeException("Failed to load confif file ");
		 }
	 }
	 
	 
	 

	 	public static String  getProperty(String key ) {
	 		
	 		return prop.getProperty(key);
	 	}
	 
	 	
	 	
	 	
	 	public static void connectToDB() {
	 	    try {

	 	        String url =  prop.getProperty("db.url");
	 	        String user = prop.getProperty("db.user");
	 	        String pass = prop.getProperty("db.password");

	 	        connection = DriverManager.getConnection(url, user, pass);

	 	        System.out.println("DB Connected ✅");

	 	    } catch (Exception e) {
	 	        e.printStackTrace();
	 	    }
	 	
	 	    |}
	 	
	 	
	 
	
}
