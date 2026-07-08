package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DatePickerPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public DatePickerPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By dateBtn = By.id("datePickerMonthYearInput");

    public void selectDate(String targetDate, String targetMonth, String targetYear){
        driver.findElement(dateBtn).click();
        while(true){

        }
    }

}
