package pojo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddProduct {

	
	private String tc_Id;
	
	private  String productName;
	
	
	 

	public AddProduct(String tc_Id, String productName, String category, String quantity, String pricePerUnit,
			String selectVendor ,String expectedResult) {
		super();
		this.tc_Id = tc_Id;
		this.productName = productName;
		this.category = category;
		this.quantity = quantity;
		this.pricePerUnit = pricePerUnit;
		this.selectVendor = selectVendor;
		
		this.expectedResult=expectedResult;
	}

	


	private String  category;
	
	

	private String quantity;

	private String pricePerUnit;
	
	
	
	private String selectVendor;



    private String expectedResult;


	public String getCategory() {
		return category;
	}



	public void setCategory(String category) {
		this.category = category;
	}



	public String getQuantity() {
		return quantity;
	}



	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}



	public String getPricePerUnit() {
		return pricePerUnit;
	}



	public void setPricePerUnit(String pricePerUnit) {
		this.pricePerUnit = pricePerUnit;
	}



	public String getSelectVendor() {
		return selectVendor;
	}



	public void setSelectVendor(String selectVendor) {
		this.selectVendor = selectVendor;
	}



	public String getTc_Id() {
		return tc_Id;
	}



	public void setTc_Id(String tc_Id) {
		this.tc_Id = tc_Id;
	}



	public String getProductName() {
		return productName;
	}



	public void setProductName(String productName) {
		this.productName = productName;
	}



	public String getExpectedResult() {
		return expectedResult;
	}
	
	

	
	
	
}
