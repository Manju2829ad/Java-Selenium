package com.project.genericutils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

	
	
	
	private static final Properties prop =new Properties();
	
	private ConfigReader() {
		
	}
	
	
	static {
		
		try {
			
	FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
	
	prop.load(fis);
	
		} catch(Exception e) {
	
			throw new RuntimeException("Failed to load config.properties file",e);
			
		}
	}
	
	public static String get(String key) {
		
		if(key==null || key.isEmpty()) {
			throw new IllegalArgumentException("Key cannot be null or empty");
		} 
		
		else if(!prop.containsKey(key)) {
			throw new IllegalArgumentException("Key not found in config.properties: " + key);
		}
		return prop.getProperty(key);
	}
	
	
	
}
