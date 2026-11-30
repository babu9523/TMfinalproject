package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

        features = "src/test/resources/Features/checkout.feature",
        glue = {"stepDefinition", "hooks"},
//        tags = "@login",
        plugin = {"pretty", "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},


        //glue is used to specify the package(s) where the step definition and hooks classes are located.
        // It tells Cucumber where to find the Java methods that implement the steps defined in the feature files.


        //plugin ={"pretty","reports"}
        monochrome = true //monochrome is used to make the console output more readable by removing unnecessary characters and formatting


)


public class runnerClass extends AbstractTestNGCucumberTests {


}
