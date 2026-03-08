package com.project.genericutils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class JavaUtility {

	
	
	
	public static  String getFutureDate(int daysToAdd) {
		
		
		LocalDate futureDate = LocalDate.now().plusDays(daysToAdd);
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		
		
		return futureDate.format(formatter);
	}
	
	
	
	public static String generateRandomtext() {

	    String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
	    Random random = new Random();
	    StringBuilder randomText = new StringBuilder();

	    for (int i = 0; i < 6; i++) {   // length of random text
	        int index = random.nextInt(characters.length());
	        randomText.append(characters.charAt(index));
	    }

	    return randomText.toString();
	}
	
}
