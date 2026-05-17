package pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

@Log4j2
public class AccountPage extends BasePage{

    public AccountPage(WebDriver driver) { super(driver); }

    //элементы страницы
    private final By TITLE = By.xpath("//*[@id=\"pagecontent\"]/div[1]/h2");

    //методы
    public String getTitle() {
        log.info("Getting tittle from page for assert");
        return driver.findElement(TITLE).getText();//вытаскиваем уникальное значение со страницы
    }

    @Override
    public AccountPage isPageOpened(){
        log.info("Account created successful. Account page is open");
        wait.until(ExpectedConditions.visibilityOfElementLocated(TITLE));
        return this;
    }
}
