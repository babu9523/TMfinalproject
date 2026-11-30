package stepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.registerpage;

import java.io.IOException;

public class regsiterSteps {
    @Given("user on the register page")
    public void userOnTheRegisterPage() throws IOException, InterruptedException {

        registerpage.registersetup();
        
    }


    @When("user enter the registration details {string},{string},{string} ,{string}")
    public void userEnterTheRegistrationDetails(String ussname, String eamiluser, String passuser, String confpass) throws InterruptedException
    {
        registerpage.registertest(ussname, eamiluser, passuser, confpass);

    }


    @Then("customer registration successful")
    public void customerRegistrationSuccessful() {



    }
}
