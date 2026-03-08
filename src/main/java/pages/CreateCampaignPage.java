package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.project.genericutils.DriverManager;
import com.project.genericutils.JavaUtility;

public class CreateCampaignPage {

    WebDriver driver;

    public CreateCampaignPage() {
        this.driver = DriverManager.getDriver();
        PageFactory.initElements(driver, this);
    }

    // =========================
    // Locators
    // =========================

    @FindBy(name = "campaignName")
    private WebElement campaignName;

    @FindBy(name = "campaignStatus")
    private WebElement campaignStatus;

    @FindBy(name = "targetSize")
    private WebElement targetSize;

    @FindBy(name = "expectedCloseDate")
    private WebElement expectedDate;

    @FindBy(name = "targetAudience")
    private WebElement targetAudience;

    @FindBy(xpath="//textarea[@name='description']")
    private WebElement description;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement submitButton;

    // =========================
    // Business Actions
    // =========================

    public void enterCampaignName(String name) {
    	
    	
        campaignName.sendKeys(name+""+JavaUtility.generateRandomtext());
    }

    public void enterCampaignStatus(String status) {
        campaignStatus.sendKeys(status); // use Select if dropdown
    }

    public void enterTargetSize(String size) {
    	
    	
    	targetSize.clear();
        targetSize.sendKeys(size);
    }

    public void enterExpectedDate(String date) {
//        expectedDate.clear();
        expectedDate.sendKeys(date);
    }

    public void enterTargetAudience(String audience) {
        targetAudience.sendKeys(audience);
    }

    public void enterDescription(String desc) {
    	
    	System.out.println("inside the enter description method");
    	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    	    // Wait until visible
    	    wait.until(ExpectedConditions.visibilityOf(description));

    	    // Scroll to element (very important)
    	    ((JavascriptExecutor) driver)
    	            .executeScript("arguments[0].scrollIntoView(true);", description);

    	    // Wait until clickable
    	    wait.until(ExpectedConditions.elementToBeClickable(description));

    	    description.clear();
    	    description.sendKeys(desc);
    }

    public void clickSubmit() {
    
    	
    	System.out.println("inside the click button");
        submitButton.click();
    }

    // High level business method
    public void createCampaign(String name, String status, String size,
                               String date, String audience, String desc) throws InterruptedException {

        enterCampaignName(name);
        enterCampaignStatus(status);
        enterTargetSize(size);
        enterExpectedDate(date);
        
      //  Thread.sleep(4000);
        enterTargetAudience(audience);
       enterDescription(desc);
       
         // entered the descritpion 
       
       
        clickSubmit();
    }
    
    
    
    public void waitForPageToLoad() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(campaignName));
    }
    
    

    
    
}