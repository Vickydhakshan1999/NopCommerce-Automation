package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class searchPage {
    WebDriver driver;

    By searchbox = By.id("small-searchterms");
    By searchbtn = By.xpath("//button[normalize-space()='Search']");
    By results = By.cssSelector(".product-item");

    public searchPage(WebDriver driver){
        this.driver = driver;
    }
    public void enterproduct(String product){
        driver.findElement(searchbox).sendKeys(product);
     
    }

    public void clickSearch(){
        driver.findElement(searchbtn).click();
    }

    public boolean isResultIsDisplayed(){
        return driver.findElements(results).size()>0;
    }
}

