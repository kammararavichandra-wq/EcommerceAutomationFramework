
package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ProductsPage;

public class ProductTest {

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
    public void verifyFifthProduct() {
        ProductsPage productsPage =
            new ProductsPage(driver);

        Assert.assertTrue(
            productsPage.getProductCount() >= 5,
            "At least five products should be displayed"
        );

        String fifthProduct =
            productsPage.getFifthProductName();

        System.out.println(
            "Fifth product: " + fifthProduct
        );

        Assert.assertFalse(
            fifthProduct.isEmpty(),
            "Fifth product name should not be empty"
        );
    }

//    @AfterMethod(alwaysRun = true)
//    public void tearDown() {
//        if (driver != null) {
//            driver.quit();
//        }
   // }
}
