
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage {

    private final WebDriver driver;

    private final By username =
            By.id("user-name");

    private final By password =
            By.id("password");

    private final By loginButton =
            By.id("login-button");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String value) {
        driver.findElement(username).sendKeys(value);
    }

    public void enterPassword(String value) {
        driver.findElement(password).sendKeys(value);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }
    public String getErrorMessage() {
        By errorMessage = By.cssSelector("[data-test='error']");

        return new WebDriverWait(
            driver, java.time.Duration.ofSeconds(5)
        ).until(
            ExpectedConditions.visibilityOfElementLocated(errorMessage)
        ).getText();
    }
}
