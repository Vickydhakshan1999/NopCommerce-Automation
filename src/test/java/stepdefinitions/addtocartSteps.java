package stepdefinitions;
import org.testng.Assert;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.addtocartPage;

public class addtocartSteps {
    addtocartPage cart;

    @Given("user on home page")
    public void user_on_home_page(){
        Hooks.driver.get("https://demo.nopcommerce.com/");
        cart = new addtocartPage(Hooks.driver);
    }

    @When("user searches for {string}")
    public void user_searches_for_laptop(String product) {
        cart.searchProducts(product);
    
}
@When("user select the first product")
public void user_select_the_first_product() {
    cart.selectfirstproduct();
   
}
@When("user clicks add to cart")
public void user_clicks_add_to_cart() {
    cart.addtocart();
   
}
@Then("product be added to the cart")
public void product_be_added_to_the_cart() {
    Assert.assertTrue(cart.isproductisadded());
   
}
    
}
