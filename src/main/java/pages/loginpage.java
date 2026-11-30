package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.driverfactory;
import utilities.utilityFetchProperty;

import java.io.IOException;
import java.time.Duration;

public class loginpage {

    static WebDriver driver;

    public static void setup() throws IOException, InterruptedException {

        driverfactory.initializeddriver();
        driverfactory.getDriver().get(utilityFetchProperty.fetchPropertyvalue("url"));
        driverfactory.getDriver().manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driverfactory.getDriver(), Duration.ofSeconds(10));

        Actions act = new Actions(driverfactory.getDriver());

        WebElement account = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Account')]")));
        act.moveToElement(account).perform();
        WebElement log = wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Login")));
        act.moveToElement(log);
        act.click().build().perform();

        wait.until(ExpectedConditions.urlContains("/login"));

    }


    public static void logintest(String Username, String Password) throws InterruptedException {


        WebDriverWait wait1 = new WebDriverWait(driverfactory.getDriver(), Duration.ofSeconds(5));

        wait1.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='txt-email']")));

        WebElement user = driverfactory.getDriver().findElement(By.xpath("//input[@id='txt-email']"));
        user.sendKeys(Username);

        WebElement pass = driverfactory.getDriver().findElement(By.xpath("//input[@id='txt-password']"));
        pass.sendKeys(Password);

        WebElement login = driverfactory.getDriver().findElement(By.xpath("//button[text()='Login']"));
        Thread.sleep(3000);


        JavascriptExecutor js = (JavascriptExecutor) driverfactory.getDriver();
        js.executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'})", login);


        WebDriverWait wait = new WebDriverWait(driverfactory.getDriver(), Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(login));
       js.executeScript("arguments[0].click()", login);

      Thread.sleep(5000);
    }

//    public static void productpage() {
//
//        String actual = driverfactory.getDriver().findElement(By.xpath("//span[text()='Products']")).getText();
//        //String actual = driver.findElement(By.xpath("//span[text()='Products']")).getText();
//        String expected = "Products";
//
//        if (actual.equals(expected)) {
//
//            System.out.println("login successful on the product v1 page");
//        } else {
//            System.out.println("Login failed or not on the product page");
//        }
//
//    }
}
