package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.driverfactory;

import java.time.Duration;
import java.util.List;

public class checkout {

    static WebDriver driver;
    // 1. View cart items

    public static void shippingdetails( String fullname, String email, String phone, String state, String city, String address, String zipcode) throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driverfactory.getDriver(), Duration.ofSeconds(10));

        JavascriptExecutor js = (JavascriptExecutor) driverfactory.getDriver();

        js.executeScript("window.scrollBy(0, 300);");
        Thread.sleep(3000);

        WebElement addressDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select")));
        Select select = new Select(addressDropdown);
        select.selectByVisibleText("Add new address...");

        WebElement name = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Full Name']")));
        name.clear();
        name.sendKeys(fullname);

        WebElement emailField = driverfactory.getDriver().findElement(By.xpath("//input[@placeholder='Email']"));
        emailField.clear();
        emailField.sendKeys(email);

        WebElement phoneField = driverfactory.getDriver().findElement(By.xpath("//input[@name='address[phone]']"));
        phoneField.clear();
        phoneField.sendKeys(phone);

        WebElement stateField = driverfactory.getDriver().findElement(By.xpath("//input[@placeholder='State']"));
        stateField.clear();
        stateField.sendKeys(state);
        WebElement cityField = driverfactory.getDriver().findElement(By.xpath("//input[@placeholder='City']"));
        cityField.clear();
        cityField.sendKeys(city);

        WebElement addressField = driverfactory.getDriver().findElement(By.xpath("//input[@placeholder='Address']"));
        addressField.clear();
        addressField.sendKeys(address);

        WebElement zipField = driverfactory.getDriver().findElement(By.xpath("//input[@placeholder='Zip code']"));
        zipField.clear();
        zipField.sendKeys(zipcode);

        System.out.println("Shipping details entered successfully");
    }

    public static void shippingmethod(String shipping) {

//        WebDriverWait wait = new WebDriverWait(driverfactory.getDriver(), Duration.ofSeconds(10));
//
//        WebElement shippingoption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='shipping-method-8']//label[contains(normalize-space(.),'" + shipping + "')]")));
//
//        shippingoption.click();
//
//        System.out.println("Shipping method selected: " + shipping);
    }


    public static void paymentmethod(String payment, String notes) {


//        List<WebElement> frames = driverfactory.getDriver().findElements(By.tagName("iframe"));
//
//        System.out.println("Number of iframes: " + frames.size());


//        WebDriverWait wait = new WebDriverWait(driverfactory.getDriver(), Duration.ofSeconds(10));
//
//        List<WebElement> options = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//label")));
//
//        for (WebElement option : options) {
//            if (option.getText().contains("Cash on delivery"))
//            {option.click();
//                System.out.println("COD selected successfully");
//                break;
//            }
//        }


        //JavascriptExecutor js = (JavascriptExecutor) driverfactory.getDriver();
       // WebElement paymentmethod = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[contains(normalize-space(.),'" + payment + "')]")));
      //  js.executeScript("arguments[0].click();", paymentmethod);
      //  paymentmethod.click();

       // WebElement paymentmethod = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[contains(.,'Cash on delivery')]")));
        //JavascriptExecutor js = (JavascriptExecutor) driverfactory.getDriver();
       // js.executeScript("arguments[0].click();", paymentmethod);
     //  paymentmethod.click();
       // wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'pay money directly')]")));
        //System.out.println("COD selected successfully");
     //   System.out.println("Payment method selected: " + payment);
       // WebElement notesField = driverfactory.getDriver().findElement(By.xpath("//textarea[@id='description']"));
      //  notesField.clear();
      //  notesField.sendKeys(notes);
      //  System.out.println("Order notes entered successfully");
    }


    public static void placeorder() {

        WebDriverWait wait = new WebDriverWait(driverfactory.getDriver(), Duration.ofSeconds(10));

        WebElement checkout = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Checkout']")));
        JavascriptExecutor js = (JavascriptExecutor) driverfactory.getDriver();

        js.executeScript("arguments[0].scrollIntoView({block:'center'});", checkout);
        js.executeScript("arguments[0].click();", checkout);
      //  wait.until(ExpectedConditions.elementToBeClickable(checkout));
     //   checkout.click();
        System.out.println("Checkout button clicked successfully");
    }



    public static void verifyorder() {

        WebDriverWait wait = new WebDriverWait(
                driverfactory.getDriver(), Duration.ofSeconds(15));

        WebElement confirmation = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h3[contains(text(),'Your order is successfully placed')]")));


        System.out.println(confirmation.getText());
        String actual = confirmation.getText();
        String expected = "Your order is successfully placed";

        if (actual.equals(expected))
        {System.out.println("Order placed successfully");
        } else
        {
            System.out.println("Order placement failed");
        }
    }
}






