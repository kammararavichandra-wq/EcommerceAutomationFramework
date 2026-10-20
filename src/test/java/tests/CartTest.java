
package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ProductsPage;

public class CartTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
    }

    @Test
    public void verifyAddToCart() {
        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.addBackpackToCart();

        Assert.assertEquals(
            productsPage.getCartCount(),
            "1",
            "Cart should contain one item"
        );

        System.out.println("Add-to-cart test passed!");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        // Keep the browser open while learning.
    }
}
