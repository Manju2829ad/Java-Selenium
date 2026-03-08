package com.project.genericutils;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebDriverUtility {

	
	// to launch the browser 
	
	public static void  launchBrowser(String browser,String url) {
		
		WebDriver driver=null;
		
		if(browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver=new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
		}
		else {
			System.out.println("invalid browser");
		}
		
		if(url!=null) {
			driver.get(url);
		}
		else {
			 throw new NullPointerException("url should not be null");
	
	}
}
	
	
	// maximize the browser 
	
	public static void maximizeBrowser(WebDriver driver) {
		
		driver.manage().window().maximize();
	}
	
	// to close the browser 
	
	public static void closeBrowser(WebDriver driver) {
		
		driver.quit();
	}
	
	
	// implicit wait 
	public void implicitWait(WebDriver driver,int seconds) {
		
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(seconds));
	}
	
	//refresh the page 
	
	public static void refreshPage(WebDriver driver) {
		
		driver.navigate().refresh();
	}
	
	
	public void navigateToUrl(WebDriver driver,String url) {
		
		driver.get(url);
	}
	// explicit wait 
	
	
	public WebElement waitForElementoBeVisible(WebDriver driver,By locator, int seconds) {
		
		
		return new  WebDriverWait(driver,Duration.ofSeconds(seconds)).until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	
	
	// wait for element to be clickable 
	
	public WebElement waitForElementoBeClickable(WebDriver driver,WebElement element, int seconds) {
		
		return new WebDriverWait(driver,Duration.ofSeconds((seconds))).until(ExpectedConditions.elementToBeClickable(element));
	}
	
	// wait for element to be visible using locator
	public WebElement waitForElementVisible(WebDriver driver, By locator, int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
	
	// wait and click
	
	public void waitAndClick(WebDriver driver,WebElement element, int seconds) {
		
		
	 new  WebDriverWait(driver,Duration.ofSeconds(seconds)).until(ExpectedConditions.elementToBeClickable(element)).click();
	 
	}
	
	//Dropdown select 
	
	//Select by  visible text 
	
	
	public void selectByVisibleText(WebDriver driver, By locator,String text, int seconds) {
	
	      WebElement dropdown= waitForElementoBeVisible(driver,locator,seconds);
	      
	      new Select(dropdown).selectByVisibleText(text);
		
	}
	
	// select by value
	
	public void selectByValue(WebDriver driver,By locator,String value,int seconds) {
		

		WebElement dropdown =waitForElementoBeVisible(driver,locator,seconds);
		
		new Select(dropdown).selectByValue(value);
	}
	
	// select by index
	
	public void selectByIndex(WebDriver driver, By locator, int index, int seconds) {
		
		WebElement dropdown = waitForElementoBeVisible(driver, locator,seconds);
		
		new Select(dropdown).selectByIndex(index);
	}
	
	
	
	// window handling 
	
	
	public  void switchToWindow(WebDriver driver,String partialTitle, int seconds) {

		Set<String> windowHandles= driver.getWindowHandles();
		
		Iterator<String> it = windowHandles.iterator();
		
		
		while(it.hasNext()) {
			
			driver.switchTo().window(it.next());
			
			if(driver.getTitle().contains(partialTitle)) {
				break;
			}
		}
		
				
}
	
	//alert handling 
	
	public void acceptAlert(WebDriver driver,int seconds) {
		
		Alert alert = new WebDriverWait(driver,Duration.ofSeconds(seconds)).until(ExpectedConditions.alertIsPresent());
		
		alert.accept();
		
		
	}
	
	public void dismissAlert(WebDriver driver,int seconds) {
		
		Alert alert = new WebDriverWait(driver,Duration.ofSeconds(seconds)).until(ExpectedConditions.alertIsPresent());
		
		alert.dismiss();
		
		
	}
	
	
	   public String getAlertText(WebDriver driver, int seconds) {
	        Alert alert = new WebDriverWait(driver, Duration.ofSeconds(seconds))
	                .until(ExpectedConditions.alertIsPresent());
	        return alert.getText();
	    }
	   
	   
	   
	   // frame handling
	   
	
	   
	   public void switchToFrame(WebDriver driver, int index) {
	        driver.switchTo().frame(index);
	    }
	   
	   
	   
	   /* ========== Actions ========== */

	    public void moveToElement(WebDriver driver, WebElement element) {
	        new Actions(driver).moveToElement(element).perform();
	    }

	    public void moveToElementAndClick(WebDriver driver, WebElement element) {
	        new Actions(driver).moveToElement(element).click().perform();
	    }

	    public void clickUsingActions(WebDriver driver, WebElement element) {
	        new Actions(driver).click(element).perform();
	    }

	    public void rightClick(WebDriver driver, WebElement element) {
	        new Actions(driver).contextClick(element).perform();
	    }

	    public void doubleClick(WebDriver driver, WebElement element) {
	        new Actions(driver).doubleClick(element).perform();
	    }

	    
	    public void clickUsingJS(WebDriver driver, WebElement element) {
	        ((JavascriptExecutor) driver)
	                .executeScript("arguments[0].click();", element);
	    }

	    public void scrollIntoView(WebDriver driver, WebElement element) {
	        ((JavascriptExecutor) driver)
	                .executeScript("arguments[0].scrollIntoView(true);", element);
	    }

	    public void scrollDown(WebDriver driver, int pixels) {
	        ((JavascriptExecutor) driver)
	                .executeScript("window.scrollBy(0," + pixels + ")");
	    }

	    public void scrollUp(WebDriver driver, int pixels) {
	        ((JavascriptExecutor) driver)
	                .executeScript("window.scrollBy(0,-" + pixels + ")");
	    }

	    public void setValueUsingJS(WebDriver driver, WebElement element, String value) {
	        ((JavascriptExecutor) driver)
	                .executeScript("arguments[0].value='" + value + "';", element);
	    }

	    /* ========== Common ========== */

	    public void clearAndType(WebDriver driver, WebElement element, String value) {
	        element.clear();
	        element.sendKeys(value);
	    }
}


