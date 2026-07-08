package pages.Forms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PracticeForm {
    protected WebDriver driver;
    private WebDriverWait wait;
    public PracticeForm(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    private By nameInput = By.id("name");
    private By emailInput = By.id("email");
    private By mobileInput = By.id("mobile");
    private By genderRadioButton = By.id("gender");
    private By dobInput = By.id("dob");
    private By subjectInput = By.id("subjects");
    private By hobbiesCheckbox = By.id("hobbies");
    private By uploadFileButton = By.id("picture");
    private By currentAddressTextArea = By.xpath("//textarea[@placeholder='Currend Address']");

    private By stateDropDown = By.id("state");
    private By cityDropDown = By.id("city");
    private By loginButton = By.cssSelector("btn btn-primary");

    public void enterNameInput(String name){
        wait.until(ExpectedConditions.elementToBeClickable(nameInput));
        driver.findElement(nameInput).sendKeys(name);
    }
    public void enterEmailInput(String email){
        wait.until(ExpectedConditions.elementToBeClickable(emailInput));
        driver.findElement(nameInput).sendKeys(email);
    }
    public void enterMobileInput(String mobile){
        wait.until(ExpectedConditions.elementToBeClickable(mobileInput));
        driver.findElement(nameInput).sendKeys(mobile);
    }



}
