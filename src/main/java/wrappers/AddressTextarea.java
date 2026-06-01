package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

@Log4j2
public class AddressTextarea {

    WebDriver driver;
    String addressLabel;//переменная для выбора столбца
    String label;//переменная для выбора поля

    public AddressTextarea(WebDriver driver, String addressLabel, String label) {//конструктор с двумя переменными
        this.driver = driver;
        this.addressLabel = addressLabel;
        this.label = label;
    }

    public void write(String text) {
        log.info("Write text in address field");
        driver.findElement(By.xpath(String.format("//*[contains(text(), '%s')]/ancestor::" +
                "div[contains(@class, 'edit-view-row-item')]//*[contains(text(), '%s')]//ancestor::" +
                "tr//textarea", addressLabel, label))).sendKeys(text);

    }
}
