package pages.Widgets;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Accordion {
    protected WebDriver driver;
    private WebDriverWait wait;
    public Accordion(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    private By accordinButton = By.id("headingTwentyOne");
    private By textBody = By.className("text-justify");
    public void clickAccordionButton(){
        driver.findElement(accordinButton).click();
    }
    public String isDisplayTextInside(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(textBody));
        return driver.findElement(textBody).getText();
    }
}
