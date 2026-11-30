package stepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.cartpage;
import pages.checkout;
import pages.loginpage;
import pages.productpage;

import java.io.IOException;

public class checkoutSteps {

    @Given("user is on  checkout page with item {string}")
    public void userIsOnCheckoutPageWithItem(String item) throws IOException, InterruptedException {

        loginpage.setup();
        loginpage.logintest("babu17a123@yopmail.com", "test123");
        productpage.products(item);
        productpage.addtocart(item);
        cartpage.verifyCartItem(item);
        cartpage.checkoutpage();
    }



    @When("user enters checkout details {string} {string} {string} {string} {string} {string} {string} {string} {string} {string}")
    public void userEntersCheckoutDetails(String fullname, String email, String phone, String state, String city, String address, String zipcode, String shipping, String payment, String notes) throws InterruptedException {


        checkout.shippingdetails(fullname, email, phone, state, city, address, zipcode);
        checkout.shippingmethod(shipping);
        checkout.paymentmethod(payment, notes);

    }


    @Then("order should be placed successfully")
    public void orderShouldBePlacedSuccessfully() {

        checkout.placeorder();
        checkout.verifyorder();
    }


}
