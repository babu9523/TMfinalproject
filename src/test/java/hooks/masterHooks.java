package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utilities.driverfactory;

public class masterHooks {


    //@After

    // public void tearDown(){

    // driverfactory.getDriver().close();

    //@Before // runs before each method

    // public void setup(){

    //
    // }


    @After //runs after each scenario
    public void takeScraenshotOnFailure(Scenario sc) throws InterruptedException {
        if (sc.isFailed()) {
            Thread.sleep(2000);
            String screenshotName = sc.getName().replaceAll(" ", "_");
            //get the name of the scenario and replace spaces with underscores bocause spaces are not allowed in file names

            final byte[] screenshot = ((TakesScreenshot) driverfactory.getDriver()).getScreenshotAs(OutputType.BYTES);

            sc.attach(screenshot, "image/png", screenshotName);
            // attach method is used to attach the screenshot to the report

            // with the name of the scenario and the format of the screenshot
        }
        driverfactory.getDriver().quit();
    }


}
