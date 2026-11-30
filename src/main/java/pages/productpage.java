package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.driverfactory;

import java.io.IOException;
import java.time.Duration;

public class productpage {


    static WebDriver driver;

    public static void products(String item) throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driverfactory.getDriver(), Duration.ofSeconds(10));

        WebElement productpaage = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[@href='https://ecom.gotechmasters.com/products' and normalize-space()='Product'])[1]")));
        productpaage.click();


        WebElement product = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='" + item + "']")));

        JavascriptExecutor js = (JavascriptExecutor) driverfactory.getDriver();
        js.executeScript("arguments[0].scrollIntoView({block:'center'})", product);

        Thread.sleep(3000);
        product.click();

        WebElement addtocart = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Add to cart')]")));


        JavascriptExecutor js1 = (JavascriptExecutor) driverfactory.getDriver();

        js1.executeScript("arguments[0].scrollIntoView({block:'center'})", addtocart);

        Thread.sleep(3000);

        addtocart.click();

        Thread.sleep(3000);
    }

public static void addtocart(String item) throws InterruptedException {

    WebDriverWait wait = new WebDriverWait(driverfactory.getDriver(), Duration.ofSeconds(10));

    Actions act = new Actions(driverfactory.getDriver());

    WebElement addtocart = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Cart')]")));
    act.moveToElement(addtocart).perform();

    WebElement viewcart = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='View cart']")));
    act.moveToElement(viewcart);
    act.click().build().perform();
    Thread.sleep(4000);
    wait.until(ExpectedConditions.urlContains("/cart"));
    JavascriptExecutor js2 = (JavascriptExecutor) driverfactory.getDriver();
    js2.executeScript( "window.scrollTo({top: document.body.scrollHeight, behavior: 'smooth'}); setTimeout(() => window.scrollTo({top: 0, behavior: 'smooth'}), 1500);");
    Thread.sleep(5000);
}
}
