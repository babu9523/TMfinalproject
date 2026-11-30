package pages;

import org.openqa.selenium.*;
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


        // Handle cookie consent popup if displayed

        // Step 1: Handle cookie consent popup
        try {
            WebElement cookieAgree = driverfactory.getDriver().findElement(By.cssSelector("button.js-cookie-consent-agree"));

            if (cookieAgree.isDisplayed()) {
                wait.until(ExpectedConditions.elementToBeClickable(cookieAgree));
                cookieAgree.click();

                System.out.println("Cookie consent accepted");
            }

        } catch (NoSuchElementException e) {
            System.out.println("Cookie popup not displayed");
        }







// Handle cookie consent popup if displayed


        WebElement checkout = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(normalize-space(), 'Proceed To Checkout')]")));
//          driverfactory.getDriver().findElement(By.xpath(" //button[contains(normalize-space(), 'Proceed To Checkout')]"));
        JavascriptExecutor js = (JavascriptExecutor) driverfactory.getDriver();
        js.executeScript("arguments[0].scrollIntoView({block:'center'})", checkout);
        wait.until(ExpectedConditions.elementToBeClickable(checkout));
// ///////////////////////



    //    System.out.println("Element at checkout button center: " + blocker);

        /// //////////
//        checkout.click();
        Thread.sleep(4000);

        //Thread.sleep(1000);

        // Click using JavaScript
        js.executeScript("arguments[0].click();", checkout);

        System.out.println("Proceed To Checkout button clicked");

        wait.until(ExpectedConditions.urlContains("/checkout"));

        System.out.println("Checkout page opened successfully");

      //  wait.until(ExpectedConditions.urlContains("/checkout"));
      //  Thread.sleep(4000);

    }

}
