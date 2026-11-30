package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.driverfactory;
import utilities.utilityFetchProperty;

import java.io.IOException;
import java.time.Duration;

public class registerpage {


    static WebDriver driver;

    public static void registersetup() throws IOException, InterruptedException {

        driverfactory.initializeddriver();
        driverfactory.getDriver().get(utilityFetchProperty.fetchPropertyvalue("url"));
        driverfactory.getDriver().manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driverfactory.getDriver(), Duration.ofSeconds(10));

        Actions act = new Actions(driverfactory.getDriver());

        WebElement account = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Account')]")));
        //driverfactory.getDriver().findElement(By.xpath("//span[contains(text(),'Account')]"));
        act.moveToElement(account).perform();

        WebElement log = wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Register")));
        //driverfactory.getDriver().findElement(By.partialLinkText("Login"));
        act.moveToElement(log);
        act.click().build().perform();

        wait.until(ExpectedConditions.urlContains("register"));

        Thread.sleep(3000);
    }

    public static void registertest(String name, String emailid, String userpass, String passconfirm) throws InterruptedException {


        WebDriverWait wait = new WebDriverWait(driverfactory.getDriver(), Duration.ofSeconds(30));

        JavascriptExecutor js = (JavascriptExecutor) driverfactory.getDriver();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='txt-name']"))).sendKeys(name);
        driverfactory.getDriver().findElement(By.xpath("//input[@id='txt-email']")).sendKeys(emailid);
        driverfactory.getDriver().findElement(By.xpath("//input[@id='txt-password']")).sendKeys(userpass);
        driverfactory.getDriver().findElement(By.xpath("//input[@id='txt-password-confirmation']")).sendKeys(passconfirm);



        WebDriverWait wait2 = new WebDriverWait(driverfactory.getDriver(), Duration.ofSeconds(30));


        // Handle terms and conditions checkbox
        WebElement checkbox = wait2.until(ExpectedConditions.presenceOfElementLocated(By.id("agree-terms-and-policy")));

        js.executeScript("arguments[0].scrollIntoView({block:'center'});", checkbox);

        if (!checkbox.isSelected()) {js.executeScript("arguments[0].click();", checkbox);}

        wait.until(ExpectedConditions.elementToBeSelected(checkbox));

        System.out.println("Terms checkbox selected successfully");
        WebElement register = driverfactory.getDriver().findElement(By.xpath("//button[text()='Register']"));


        js.executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'})", register);

        wait2.until(ExpectedConditions.elementToBeClickable(register));
        Thread.sleep(3000);
        register.click();

        Thread.sleep(3000);
    }


}
