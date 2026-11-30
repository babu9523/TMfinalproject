package stepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.cartpage;
import pages.loginpage;
import pages.productpage;
import utilities.driverfactory;

import java.io.IOException;

public class cartsteps {

    @Given("user is on the cart page with item {string}")
    public void userIsOnTheCartPageWithItem(String item) throws InterruptedException, IOException {

        loginpage.setup();
        loginpage.logintest("babu17a123@yopmail.com" ,  "test123");
        productpage.products(item);
        productpage.addtocart(item);
    }

    @When("The item {string} should be displayed in the cart")
    public void theItemShouldBeDisplayedInTheCart(String item) {

        cartpage.verifyCartItem(item);

    }



    @Then("the user should be navigated to the checkout page")
    public void theUserShouldBeNavigatedToTheCheckoutPage() throws InterruptedException {
        cartpage.checkoutpage();


    }
}
