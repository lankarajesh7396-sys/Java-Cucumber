package stepdefinitions;

import io.cucumber.java.en.*;
import pages.LoginPage;
import utilities.DriverFactory;

public class LoginSteps {

    LoginPage loginPage;

    @Given("User launches application")
    public void launchApplication() {

        DriverFactory.getDriver().get("https://www.saucedemo.com/");
        
    }

    @When("User enters username and password")
    public void login() {

        loginPage =
                new LoginPage(
                        DriverFactory.getDriver());

        loginPage.login(
                "standard_user",
                "secret_sauce");
    }

    @When("User enters username and password 2")
    public void login2() {

        loginPage =
                new LoginPage(
                        DriverFactory.getDriver());

        loginPage.login(
                "locked_out_user",
                "secret_sauce");
    }

    @When("User enters username and password 3")
    public void login3() {

        loginPage =
                new LoginPage(
                        DriverFactory.getDriver());

        loginPage.login(
                "problem_user",
                "secret_sauce");
    }

    @Then("User should see homepage")
    public void verifyHomePage() {
        System.out.println("Login Successful");
    }

    
}