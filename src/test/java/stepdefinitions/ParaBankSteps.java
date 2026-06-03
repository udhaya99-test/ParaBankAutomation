package stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import pages.AccountPage;
import pages.LoginPage;
import pages.RegisterPage;
import utils.ConfigReader;
import utils.DriverFactory;

public class ParaBankSteps {

    WebDriver driver;

    RegisterPage registerPage;
    LoginPage loginPage;
    AccountPage accountPage;

    String username;
    String password;

    @Given("User is on ParaBank registration page")
    public void openApplication() {

        driver = DriverFactory.getDriver();

        driver.get("https://parabank.parasoft.com/parabank/index.htm?ConnType=JDBC");

        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
        accountPage = new AccountPage(driver);
    }

    @When("User registers a new account")
    public void registerUser() {

        username = "user" + System.currentTimeMillis();
        password = "Test@123";

        registerPage.registerUser(username, password);
    }

    
    @And("User logs in with the created account")
    public void loginUser() {

        driver.findElement(By.linkText("Log Out")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("username"))
        );

        loginPage.login(username, password);
    }

    @Then("User should see account balance")
    public void verifyBalance() {

        String balance = accountPage.getBalance();

        System.out.println("=================================");
        System.out.println("Username : " + username);
        System.out.println("Balance  : " + balance);
        System.out.println("=================================");

        DriverFactory.quitDriver();
    }
}