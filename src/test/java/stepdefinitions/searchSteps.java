package stepdefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.searchPage;

public class searchSteps {
    searchPage search;

    @Given("user is on home page")
public void user_is_on_home_page() {
    Hooks.driver.get("https://demo.nopcommerce.com/");
    search = new searchPage(Hooks.driver);
}
@When("user enters product {string} in Search box")
public void user_enters_product_in_search_box(String product) {
    search.enterproduct(product);
}
@When("click search button")
public void click_search_button() {
    search.clickSearch();
}
@Then("search results should be displayed")
public void search_results_should_be_displayed() {
    Assert.assertTrue(search.isResultIsDisplayed());
}


}
