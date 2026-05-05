package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    By email = By.id("Email");
    By password = By.id("Password");
    By loginBtn = By.xpath("//button[text()='Log in']");

    By logoutLink = By.linkText("Log out");
By errorMsg = By.cssSelector(".message-error");

    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    public void enterEmail(String mail){
        driver.findElement(email).sendKeys(mail);
    }

    public void enterPassword(String pass){
        driver.findElement(password).sendKeys(pass);
    }

    public void clickLogin(){
        driver.findElement(loginBtn).click();
    }

    public boolean isLoginSuccessful(){
    return driver.findElements(logoutLink).size() > 0;
}

public boolean isLoginFailed(){
    return driver.findElements(errorMsg).size() > 0;
}
    
}