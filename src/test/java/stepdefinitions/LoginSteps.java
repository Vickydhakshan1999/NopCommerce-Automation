package stepdefinitions;

// import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.LoginPage;
// import utils.WebDriverFactory;

public class LoginSteps {

    
    LoginPage login;

    @Given("user is on login page")
    public void open_login_page() {
      
        login = new LoginPage(Hooks.driver);
    }

    @When("user enters email {string} and password {string}")
    public void enter_credentials(String email, String password) {
        login.enterEmail(email);
        login.enterPassword(password);
    }

    @And("user clicks login button")
    public void click_login() {
        login.clickLogin();
    }

    @Then("user should see {string}")
public void verify_result(String result) {

    if(result.equals("success")){
        Assert.assertTrue(login.isLoginSuccessful());
    } 
    else if(result.equals("failure")){
        Assert.assertTrue(login.isLoginFailed());
    }
}
}