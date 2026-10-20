
package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ProductsPage;
import pages.CheckoutPage;
import org.openqa.selenium.By;

public class CheckoutTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
    	org.openqa.selenium.chrome.ChromeOptions options =
    	        new org.openqa.selenium.chrome.ChromeOptions();

    	options.addArguments("--disable-features=PasswordLeakDetection");

    	driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
    }

    @Test
    public void verifyCheckoutInformation() {
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.openCart();
        checkoutPage.clickCheckout();
        checkoutPage.enterCustomerDetails(
        	    "Ravi", "Tester", "515001"
        	);

        	checkoutPage.clickContinue();
        	Assert.assertEquals(
        		    checkoutPage.getPageTitle(),
        		    "Checkout: Overview",
        		    "Checkout overview page should be displayed"
        		);

        		Assert.assertTrue(
        		    driver.findElement(By.className("cart_item")).isDisplayed(),
        		    "The backpack should be present in the order"
        		);

        Assert.assertEquals(
                checkoutPage.getPageTitle(),
                "Checkout: Overview",
                "Checkout overview page should be displayed");

        Assert.assertTrue(
                driver.findElement(By.className("cart_item")).isDisplayed(),
                "The backpack should be present in the order");

        System.out.println("Checkout test passed!");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        // Keep Chrome open while learning.
    }
}
