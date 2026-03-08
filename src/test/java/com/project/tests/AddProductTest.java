package com.project.tests;

import java.io.ObjectInputFilter.Config;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.project.genericutils.ConfigReader;
import com.project.genericutils.DriverManager;
import com.project.genericutils.WebDriverFactory;

import dataproviders.CreateProductDataProvider;
import pages.CreateProductPage;
import pages.DashBoard;
import pages.LoginPage;
import pojo.AddProduct;

public class AddProductTest {

	
	
	@BeforeMethod
	public void setUp() {
		
		
		WebDriver driver = WebDriverFactory.createDriver(ConfigReader.get("browser"));
		
		
		         DriverManager.setDriver(driver);
		         
		         driver.manage().window().maximize();
		         
		         
		         DriverManager.getDriver().get(ConfigReader.get("base.url"));
		
		         
		         LoginPage login = new LoginPage();
		         
		         login.login("rmgyantra", "rmgy@9999");
		         
		         
	} 
	
	
	
	@Test(dataProvider="CreateProductDataProvider",
			dataProviderClass=CreateProductDataProvider.class)
	
	public  void addProduct(AddProduct  addProduct) {
		
		
		   System.out.println("executing the test case id "+addProduct.getTc_Id());

// 
		   DashBoard dashboard = new DashBoard();
		   
		dashboard.getProductsLink().click();
		
		// click on the add product button 
		
		dashboard.getAddProduct().click();
		
		
		// fill the add proudct fields 
		
		
		CreateProductPage createProduct = new CreateProductPage();
		
		
		createProduct.enterProductName(addProduct.getProductName());
		
		createProduct.selectCategory(addProduct.getCategory());
		
		createProduct.enterQuantity(addProduct.getQuantity());
		
		createProduct.enterPricePerQuantity(addProduct.getPricePerUnit());
		
		createProduct.selectTheVendor(addProduct.getSelectVendor());
		
		try {
			createProduct.clickOnAddProudct();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	} 
	
	
	@AfterMethod
	public  void logout() {
	
		
		DriverManager.quitDriver();
		
		
	}
}
