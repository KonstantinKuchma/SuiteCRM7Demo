package pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

@Log4j2
public class ContactPage extends BasePage{

    public ContactPage(WebDriver driver) { super(driver); }

    //элементы страницы
    private final By TITLE = By.xpath("//*[@id=\"pagecontent\"]/div[1]/h2");

    //методы
    public String getTitle() {
        log.info("Getting tittle from page for assert");
        return driver.findElement(TITLE).getText();//вытаскиваем уникальное значение со страницы
    }

    @Override
    public ContactPage isPageOpened(){
        log.info("Contact created successful. Contact page is open");
        wait.until(ExpectedConditions.visibilityOfElementLocated(TITLE));
        return this;
    }
}
