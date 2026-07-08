package tests.Widgets;

import bases.BasePage;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class LoginTC extends BasePage {
    @Test
    public void testLoginSuccessful(){
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = loginPage.login("tomsmith","SuperSecretPassword!");
        Assert.assertTrue(
                homePage.isLoginIn().contains("You logged into a secure area!"),
                "Khong chuyen den trang chu duoc"
        );
    }
}
