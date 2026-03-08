package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.project.genericutils.DriverManager;

public class DashBoard {

	
	WebDriver driver ;
	
	Actions actions ;
	
	  public DashBoard() {
		  
		  this.driver = DriverManager.getDriver();
		    PageFactory.initElements(driver, this);
		    actions = new Actions(driver);
	  }
	  
	  
	  
	  @FindBy(xpath= "//button[.//span[text()='Add Product']]")
	     private WebElement addProduct; 
	  
	  
	  
	@FindBy(xpath = "//b[text()='Campaigns']")
	private WebElement  campaignHeader ;
	
	@FindBy(linkText="Products")
	private WebElement productsLink;
	
	
	@FindBy(css="div.user-icon")
	private WebElement userIcon;
	
	@FindBy(xpath= "//div[@class='dropdown-item'][1]")
   private WebElement username;
	
	
	@FindBy(xpath= "//div[@class='dropdown-item logout']")
	private WebElement logoutBtn;
	
	
	
	@FindBy(xpath="//div[@role=alert")
	private WebElement toastMessage;
	
	
	@FindBy(xpath="//button[.//span[text()='Create Campaign']]")
	private WebElement createCampaign;
	
	
	public boolean isCampaignPage() {
		
		return  driver.getCurrentUrl().contains("campaigns") ;

		
	}

	
	


	public WebElement getUserIcon() {
		return userIcon;
	}



	public void setUserIcon(WebElement userIcon) {
		this.userIcon = userIcon;
	}



	public WebElement getUsername() {
		return username;
	}



	public void setUsername(WebElement username) {
		this.username = username;
	}



	public WebElement getLogoutBtn() {
		return logoutBtn;
	}



	public void setLogoutBtn(WebElement logoutBtn) {
		this.logoutBtn = logoutBtn;
	}
	
    // business fucntions 
	
	
	public void hoverOnUserIcon() {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement userIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.user-icon")));
		
	    actions.moveToElement(userIcon).perform();

	    
	    
	}

	public void logout() {
	    hoverOnUserIcon();
	    logoutBtn.click();
	}
	
	
	private String getLoggedInUsername() {
       
		    hoverOnUserIcon();
		    
		  WebDriverWait  wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		 
		  wait.until(id-> username.isDisplayed());
		  
		return username.getText();
		
	}
	
    public String getToastMessage() {
    	 WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(10));

    	    WebElement toast = wait.until(
    	            ExpectedConditions.visibilityOfElementLocated(
    	                    By.xpath("//div[@role='alert']")
    	            )
    	    );

    	    return toast.getText();
    	
    }



    public void clickOnCreateProduct() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(addProduct));

        element.click();
    }


	public WebElement getCreateCampaign() {
		return createCampaign;
	}





	public WebElement getAddProduct() {
		return addProduct;
	}





	public WebElement getProductsLink() {
		
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(this.productsLink));
		
		
		return productsLink;
	}
    
    
	
}
	
	
