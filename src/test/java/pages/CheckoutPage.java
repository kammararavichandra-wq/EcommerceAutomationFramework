
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CheckoutPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cartLink = By.className("shopping_cart_link");
    private final By checkoutButton = By.id("checkout");
    private final By firstName = By.id("first-name");
    private final By lastName = By.id("last-name");
    private final By postalCode = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By pageTitle = By.className("title");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
    }

    public void clickCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
    }

    public void enterCustomerDetails(
            String first, String last, String postal) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName))
                .sendKeys(first);
        driver.findElement(lastName).sendKeys(last);
        driver.findElement(postalCode).sendKeys(postal);
    }


public void clickContinue() {
    wait.until(
        ExpectedConditions.elementToBeClickable(continueButton)
    ).click();

    wait.until(
        ExpectedConditions.textToBe(
            pageTitle, "Checkout: Overview"
        )
    );
}

public String getCheckoutError() {
    By errorMessage = By.cssSelector("[data-test='error']");

    return wait.until(
        ExpectedConditions.visibilityOfElementLocated(errorMessage)
    ).getText();
}


    public String getPageTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(pageTitle))
                .getText();
    }
}
