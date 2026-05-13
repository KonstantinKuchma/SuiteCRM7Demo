import io.qameta.allure.Description;
import io.qameta.allure.testng.AllureTestNg;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestContext;
import org.testng.annotations.*;
import pages.*;
import utils.TestListener;

import java.util.HashMap;


public class BaseTest {

    protected WebDriver driver;//объявили драйвер что бы использовать в наследуемых классах


    @BeforeMethod (alwaysRun = true, description = "Настройка браузера")

    public void setUp() {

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
        }

    }

    @AfterMethod(alwaysRun = true, description = "Закрытие браузера")
        //добавили (alwaysRun = true) что бы метод срабатвывал независимо от результата тестов
    public void tearDown() {
        driver.quit();
    }
}
