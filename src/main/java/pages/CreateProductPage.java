package pages;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.project.genericutils.DriverManager;

public class CreateProductPage {

	
	WebDriver driver;
	
	
	public CreateProductPage() {
		
		
		this.driver = DriverManager.getDriver();
		
		
		PageFactory.initElements(driver,this);
	
	 }
	
	
	
	@FindBy(name="productName")
	private WebElement productName;
	
	@FindBy(xpath="//select[@name='productCategory']")
	private WebElement category;
	
	
	@FindBy(name="quantity")
	private WebElement quantity;
	
	@FindBy(name="price")
	private WebElement pricePerUnit;
	
	
	@FindBy(name="vendorId")
	private WebElement selectAVendor;
	
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement addProduct;
	
	
	
	public void enterProductName(String productName) {
		
	     this.productName.sendKeys(productName);
	}
	
	public void  selectCategory(String selectDropDownText) {
		
		  Select select = new Select(category);
		  
		  select.selectByVisibleText(selectDropDownText);
		  
	}

	
	public void enterQuantity(String quantity) {
		
		
	         this.quantity.clear();
	         this.quantity.sendKeys(quantity);
		
	}
	
	public void  enterPricePerQuantity(String ppu) {
		this.pricePerUnit.clear();
		this.pricePerUnit.sendKeys(ppu);
	}
	
	
	public void selectTheVendor(String vendor) {
		
		Select select = new Select(selectAVendor) ;
			
			select.selectByVisibleText(vendor);
		}
	
	
	
	public void  clickOnAddProudct() throws InterruptedException {
		
		System.out.println("inside the add product method");
		
		this.addProduct.click();
		
	//	Thread.sleep(4000);
	}
	
}
