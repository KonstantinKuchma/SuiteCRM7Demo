package pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

@Log4j2
public class WelcomePage extends BasePage{

    public WelcomePage(WebDriver driver) { super(driver); }

    //элементы страницы
    private final By TITLE = By.xpath("//*[@id=\"about_header\"]/h1");

    //методы
    public String getTitle() {
        log.info("Getting tittle from page for assert");
        return driver.findElement(TITLE).getText();//вытаскиваем уникальное значение со страницы
    }

    @Override
    public WelcomePage isPageOpened(){
        log.info("Log in success. Welcome page is open");
        wait.until(ExpectedConditions.visibilityOfElementLocated(TITLE));
        return this;
    }
}
