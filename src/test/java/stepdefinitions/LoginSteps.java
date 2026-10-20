
package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class LoginSteps {

    private WebDriver driver;
    private WebDriverWait wait;

    @Given("the user opens the SauceDemo login page")
    public void openLoginPage() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com/");
    }

    @When("the user logs in with valid credentials")
    public void loginWithValidCredentials() {
        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");

        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button")).click();
    }

    @Then("the products page should be displayed")
    public void verifyProductsPage() {
        String title = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("title")))
                .getText();

        Assert.assertEquals(title, "Products");

        System.out.println("Cucumber login test passed!");

        // Keep Chrome open while learning.
    }
}
