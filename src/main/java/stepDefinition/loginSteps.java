package stepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.loginpage;

import java.io.IOException;

public class loginSteps {
    @Given("user on the login page")
    public void userOnTheLoginPage() throws IOException, InterruptedException {


        loginpage.setup();

    }

    @When("user enter the  valid {string} and  {string}")
    public void userEnterTheValidAnd(String username, String password) throws InterruptedException {


        loginpage.logintest(username, password);

    }

//    @Then("Login successfully")
//    public void loginSuccessfully() {
//
//
//        loginpage.productpage();
//    }
}
