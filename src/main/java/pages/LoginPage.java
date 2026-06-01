package pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

@Log4j2
public class LoginPage extends BasePage{

    //элементы страницы
    private final By LOGIN_FIELD = By.id("user_name");
    private final By PASSWORD_FIELD = By.id("username_password");
    private final By LOGIN_BUTTON = By.name("Login");

    public LoginPage(WebDriver driver) { super(driver); }

    //методы
    public LoginPage open() {//открывает страницу по указанному урлу
        log.info("LoginPage opening");
        driver.get(BASE_URL + "action=Login&module=Users&login_module=Accounts&login_action=EditView");
        return this;
    }

    @Override
    public LoginPage isPageOpened(){
        log.info("Login page is open");
        wait.until(ExpectedConditions.visibilityOfElementLocated(LOGIN_BUTTON));
        return this;
    }

    public WelcomePage login(String user, String password) {//авторизация без хардкода
        log.info("Log in with credential '{}', '{}'", user, password);
        driver.findElement(LOGIN_FIELD).sendKeys(user);
        driver.findElement(PASSWORD_FIELD).sendKeys(password);
        driver.findElement(LOGIN_BUTTON).click();
        return new WelcomePage(driver);
    }
}
