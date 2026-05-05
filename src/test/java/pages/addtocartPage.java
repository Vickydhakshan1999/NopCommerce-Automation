package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class addtocartPage {

    WebDriver driver;

    By searchbox = By.id("small-searchterms");
    By searchbtn = By.xpath("//button[normalize-space()='Search']");
    By firstproduct = By.xpath("//div[@class='item-grid']//div[1]//article[1]");
    By addtocartbtn = By.cssSelector("#add-to-cart-button-5");
    By successmsg = By.cssSelector(".content");
    public addtocartPage(WebDriver driver){
        this.driver = driver;
    }
    public void searchProducts(String product ){
        driver.findElement(searchbox).sendKeys(product);
        driver.findElement(searchbtn).click();
    }
    
    public void selectfirstproduct(){
        driver.findElement(firstproduct).click();
    }
    public void addtocart(){
        driver.findElement(addtocartbtn).click();
    }
    public boolean isproductisadded(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successmsg)).isDisplayed();
    }



    
}
