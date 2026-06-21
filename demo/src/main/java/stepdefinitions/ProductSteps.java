
package stepdefinitions;

import io.cucumber.java.en.*;
import pages.ProductPage;
import utilities.DriverFactory;


public class ProductSteps {
    
    ProductPage productPage;

    @Then("Add product to cart")
    public void addProductCard(){
        
        productPage =
                new ProductPage(
                        DriverFactory.getDriver());
        
        productPage.addProductToCart();
    }

    @Then("Checkout the product")
    public void checkoutTheCart(){

        productPage = 
                new ProductPage(
                        DriverFactory.getDriver());
        productPage.doCheckout();
        
    }
}
