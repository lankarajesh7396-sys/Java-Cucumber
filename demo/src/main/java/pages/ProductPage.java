package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductPage {
    
    WebDriver driver;

    By sauceLabsBackpackProductCart = By.id("add-to-cart-sauce-labs-backpack");
    By cart = By.xpath("//a[@data-test='shopping-cart-link']");
    By checkout = By.id("checkout");
    // By password = By.id("password");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addProductToCart() {
        
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(sauceLabsBackpackProductCart));
        element.click();
        // driver.findElement(sauceLabsBackpackProductCart)
        //       .click();
        driver.findElement(cart).click();
        // driver.findElement(password)
        //       .sendKeys(pass);
    }

    public void doCheckout(){
        driver.findElement(checkout).click();
    }

}
