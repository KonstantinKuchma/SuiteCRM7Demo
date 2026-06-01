package tests.base;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;
import pages.*;
import step.AccountStep;
import step.ContactStep;
import step.LoginStep;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;


public class BaseTest {
    protected WebDriver driver;//объявили драйвер что бы использовать в наследуемых классах
    protected WelcomePage welcomePage;
    protected LoginStep loginStep;
    protected AccountStep accountStep;
    protected AccountPage accountPage;
    protected ContactPage contactPage;
    protected ContactStep contactStep;

    @BeforeMethod (alwaysRun = true, description = "Настройка браузера")
    public void setUp() throws IOException {
        ChromeOptions options = new ChromeOptions();
        HashMap<String, Object> chromePrefs = new HashMap<>();
        chromePrefs.put("credentials_enable_service", false);
        chromePrefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", chromePrefs);

        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-infobars");

        driver = new ChromeDriver(options);//инициализируем объвленный ранее драйвер
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        welcomePage = new WelcomePage(driver);
        loginStep = new LoginStep(driver);
        accountStep = new AccountStep(driver);
        accountPage = new AccountPage(driver);
        contactPage = new ContactPage(driver);
        contactStep = new ContactStep(driver);
        }


    @AfterMethod(alwaysRun = true, description = "Закрытие браузера")
        //добавили (alwaysRun = true) что бы метод срабатвывал независимо от результата тестов
    public void tearDown() {
        driver.quit();
    }
}
