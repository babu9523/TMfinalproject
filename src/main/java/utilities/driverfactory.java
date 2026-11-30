package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.IOException;

public class driverfactory {

    private static WebDriver driver;

    public static WebDriver getDriver() {

        return driver;

    }


    public static void setDriver(WebDriver driver1) {

        driver = driver1;

    }

    public static void initializeddriver() throws IOException {
        String browsername = utilityFetchProperty.fetchPropertyvalue("browser");

        switch (browsername) {  //=edge
            case "Chrome":

                driver = new ChromeDriver();
                setDriver(driver);// setting the driver to the static variable
                break;
            case "Firefox":
                driver = new FirefoxDriver();
                setDriver(driver);
                break;
            case "Edge":
                driver = new EdgeDriver();
                setDriver(driver);
                break;
            default:
                driver = new ChromeDriver();
                setDriver(driver);
                break;
        }
    }


}
