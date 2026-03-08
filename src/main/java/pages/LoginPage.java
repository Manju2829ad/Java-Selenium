package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.project.genericutils.DriverManager;

public class LoginPage {

    private WebDriver driver;

    // locators
    private By usernameTxt = By.id("username");
    private By passwordTxt = By.id("inputPassword");
               
    private By loginBtn = By.xpath("//button[@type='submit']");
    
    private By errorMsg = By.id("errorMsg");

    // constructor
    public LoginPage() {
        this.driver = DriverManager.getDriver();
    }

    // page actions
    public void enterUsername(String username) {
        driver.findElement(usernameTxt).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordTxt).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }

    // business action
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    // validation helper
    public boolean isErrorDisplayed() {
        try {
            return driver.findElement(errorMsg).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}