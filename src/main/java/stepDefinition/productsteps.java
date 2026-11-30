package stepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.loginpage;
import pages.productpage;

import java.io.IOException;

public class productsteps {
    @Given("user on the product page")
    public void userOnTheProductPage() throws IOException, InterruptedException {

        loginpage.setup();
       loginpage.logintest("babu17a123@yopmail.com" ,  "test123");

    }

    @When("user add an item with item name {string} to the cart")
    public void userAddAnItemWithItemNameToTheCart(String item) throws InterruptedException {

        productpage.products(item);
    }

    @Then("item {string} should be added to the cart")
    public void itemShouldBeAddedToTheCart(String item) throws InterruptedException {
       productpage.addtocart(item);

    }
}
