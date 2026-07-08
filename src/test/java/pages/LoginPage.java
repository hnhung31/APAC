package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By usernameText = By.id("username");
    private By passwordText = By.id("password");
    private By loginButton = By.cssSelector("button[class='radius']");

    public HomePage login(String username, String password){
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameText)).sendKeys(username);
        driver.findElement(passwordText).sendKeys(password);
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();

        return new HomePage(driver);
    }
}
