package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.driverfactory;

import java.time.Duration;

public class cartpage {

    static WebDriver driver;
    // 1. View cart items

    public static void verifyCartItem(String item) {


        WebDriverWait wait = new WebDriverWait(driverfactory.getDriver(), Duration.ofSeconds(10));

        String actual = driverfactory.getDriver().findElement(By.xpath("//a[contains(@class,'product-name') and normalize-space()='" + item + "']")).getText();


        //findElement(By.xpath("//a[normalize-space()='" + item + "']")).getText();

        String expected = item;

        if (actual.equals(expected)) {
            System.out.println("Product displayed in cart successfully");
        } else {
            System.out.println("Product not found in cart");
        }
    }

    public static void checkoutpage() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driverfactory.getDriver(), Duration.ofSeconds(10));


        WebElement checkout = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(normalize-space(), 'Proceed To Checkout')]")));
//          driverfactory.getDriver().findElement(By.xpath(" //button[contains(normalize-space(), 'Proceed To Checkout')]"));
        JavascriptExecutor js = (JavascriptExecutor) driverfactory.getDriver();
        js.executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'})", checkout);
        wait.until(ExpectedConditions.elementToBeClickable(checkout));

        checkout.click();
        Thread.sleep(4000);

        wait.until(ExpectedConditions.urlContains("/checkout"));
        Thread.sleep(4000);


    }

}
