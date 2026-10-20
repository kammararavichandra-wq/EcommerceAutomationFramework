
package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By productCards =
        By.className("inventory_item");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );
    }

    public int getProductCount() {
        wait.until(
            ExpectedConditions.numberOfElementsToBeMoreThan(
                productCards, 0
            )
        );

        return driver.findElements(productCards).size();
    }

    public String getFifthProductName() {
        wait.until(
            ExpectedConditions.numberOfElementsToBeMoreThan(
                productCards, 4
            )
        );

        List<WebElement> products =
            driver.findElements(productCards);

        return products.get(4)
                       .findElement(By.className("inventory_item_name"))
                       .getText();
    }
    private final By addToCartButton =
            By.id("add-to-cart-sauce-labs-backpack");

    private final By cartBadge =
            By.className("shopping_cart_badge");

    public void addBackpackToCart() {
        driver.findElement(addToCartButton).click();
    }

    public String getCartCount() {
        return wait.until(
            org.openqa.selenium.support.ui.ExpectedConditions
                .visibilityOfElementLocated(cartBadge)
        ).getText();
    }
}
