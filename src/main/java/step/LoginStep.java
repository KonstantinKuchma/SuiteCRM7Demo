package step;

import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import pages.WelcomePage;

public class LoginStep {

    WebDriver driver;
    LoginPage loginPage;
    WelcomePage welcomePage;

    public LoginStep(WebDriver driver) {
        this.driver = driver;
        loginPage = new LoginPage(driver);
        welcomePage = new WelcomePage(driver);
    }

    public void auth(String user, String password) {
        loginPage.open()
                .isPageOpened()
                .login(user, password);
        welcomePage.isPageOpened();
    }
}
