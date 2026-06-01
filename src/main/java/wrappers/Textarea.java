package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

@Log4j2
public class Textarea {

    WebDriver driver;
    String label;//в дальнейшем имя поля

    public Textarea(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void write(String text) {// метод заполнения котором вместо %s подставляется label
        log.info("Write text in field");
        driver.findElement(By.xpath(String.format("//div[contains(text(), '%s')]/parent::div//textarea", label)))
                .sendKeys(text);

    }
}
