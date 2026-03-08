package com.project.genericutils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Test {

	
/*  global vairable */	  int x= 20;


	public Test() {
	
		int x=30;
		
		System.out.println("Hello im a constructor");
	 
	this.x=40;
	
	System.out.println("the value of x is "+x);
		
	System.out.println("the value of global x is "+this.x);
	}
	
	
	
	public static void main(String [] args) {
		
          Test t = new Test();
          
//		WebDriver driver = new ChromeDriver();
//	
//		System.out.println(driver.toString());
//		
		
		int a =10;
		
		int b = 20;
		
		int c = a+b;
		
		System.out.println(c);
	}
	
	
	
}

