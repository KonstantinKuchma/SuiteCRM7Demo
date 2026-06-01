package pages;

import dto.Account;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import wrappers.*;

import java.time.Duration;

import static java.lang.Thread.sleep;
@Log4j2
public class NewAccountPage extends BasePage{

    //элементы страницы
    private final By SAVE_BUTTON = By.id("SAVE");

    public NewAccountPage(WebDriver driver) { super(driver); }

    //методы
    public NewAccountPage open() {//открывает страницу по указанному урлу
        log.info("NewAccountPage opening");
        driver.get(BASE_URL + "module=Accounts&action=EditView&return_module=Accounts&return_action=DetailView");
        return this;
    }

    @Override
    public NewAccountPage isPageOpened(){
        log.info("Creation NewAccount page is open");
        wait.until(ExpectedConditions.visibilityOfElementLocated(SAVE_BUTTON));
        return this;
    }

    public NewAccountPage addNewAccount(Account account) {
        log.info("Creating new account '{}'", account);
        new Input(driver, "Name").write(account.getName());
        new Input(driver, "Office Phone").write(account.getPhone());
        new Input(driver, "Fax").write(account.getFax());
        new Input(driver, "Website").write(account.getWebsite());
        new AddressTextarea(driver, "Billing Address", "Street").write(account.getBillingstreet());
        new AddressTextarea(driver, "Shipping Address", "Street").write(account.getShippingstreet());
        new Select(driver, "Type").select(account.getType());
        new Select(driver, "Industry").select(account.getIndustry());
        new AddressInput(driver, "Billing Address","City").write(account.getCity());
        new AddressInput(driver, "Billing Address","State/Region").write(account.getState());
        new AddressInput(driver, "Shipping Address","Postal Code").write(account.getCode());
        new AddressInput(driver, "Shipping Address","Country").write(account.getCountry());
        new Textarea(driver, "Description").write(account.getDescription());
        new Checkbox(driver, "Opt Out").checkboxclick();
        new Checkbox(driver, "Invalid").checkboxclick();
        return this;
    }

    public AccountPage clickSave() {
        log.info("Saving created account");
        // создаём ожидание на 10 секунд
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // ждём, пока элемент станет видимым
        WebElement saveButton = wait.until(ExpectedConditions.visibilityOfElementLocated(SAVE_BUTTON));
        // приводим унаследованный driver к JavascriptExecutor
        JavascriptExecutor js = (JavascriptExecutor) driver;
        // клик через JavaScript
        js.executeScript("arguments[0].click();", saveButton);
        return new AccountPage(driver);
    }
}
