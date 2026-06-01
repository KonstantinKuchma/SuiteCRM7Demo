package pages;

import dto.Contact;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import wrappers.*;

import java.time.Duration;

@Log4j2
public class NewContactPage extends BasePage{

    //элементы страницы
    private final By SAVE_BUTTON = By.id("SAVE");

    public NewContactPage(WebDriver driver) { super(driver); }

    //методы
    public NewContactPage open() {//открывает страницу по указанному урлу
        log.info("NewContactPage opening");
        driver.get(BASE_URL + "module=Contacts&action=EditView&return_module=Contacts&return_action=DetailView");
        return this;
    }

    @Override
    public NewContactPage isPageOpened(){
        log.info("Creation NewContact page is open");
        wait.until(ExpectedConditions.visibilityOfElementLocated(SAVE_BUTTON));
        return this;
    }

    public NewContactPage addNewContact(Contact contact) {
        log.info("Creating new contact '{}'", contact);
        new Input(driver, "First Name").write(contact.getFirstname());
        new Input(driver, "Last Name").write(contact.getLasttname());
        new Input(driver, "Office Phone").write(contact.getOfficephone());
        new Input(driver, "Mobile").write(contact.getMobilephone());
        new Input(driver, "Job Title").write(contact.getJobtitle());
        new Input(driver, "Department").write(contact.getDepartment());
        new Input(driver, "Fax").write(contact.getFax());
        new AddressTextarea(driver, "Primary Address", "Address").write(contact.getPrimaryaddress());
        new AddressTextarea(driver, "Other Address", "Other Address").write(contact.getOtheraddress());
        new Select(driver, "Lead Source").select(contact.getLeadsource());
//        new Select(driver, "First Name").select(contact.getFirstname());
        new AddressInput(driver, "Primary Address","City").write(contact.getCity());
        new AddressInput(driver, "Other Address","State/Region").write(contact.getState());
        new AddressInput(driver, "Primary Address","Postal Code").write(contact.getCode());
        new AddressInput(driver, "Other Address","Country").write(contact.getCountry());
        new Textarea(driver, "Description").write(contact.getDescription());
        new Checkbox(driver, "Opt Out").checkboxclick();
        new Checkbox(driver, "Invalid").checkboxclick();
        return this;
    }

    public ContactPage clickSave() {
        log.info("Saving created contact");
        // создаём ожидание на 10 секунд
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // ждём, пока элемент станет видимым
        WebElement saveButton = wait.until(ExpectedConditions.visibilityOfElementLocated(SAVE_BUTTON));
        // приводим унаследованный driver к JavascriptExecutor
        JavascriptExecutor js = (JavascriptExecutor) driver;
        // клик через JavaScript
        js.executeScript("arguments[0].click();", saveButton);
        return new ContactPage(driver);
    }
}
