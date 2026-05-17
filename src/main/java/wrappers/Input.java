package wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Input {
    WebDriver driver;
    String label;//в дальнейшем имя поля

    public Input(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void write(String text) {// метод заполнения инпута "text" в котором вместо %s подставляется label
        driver.findElement(By.xpath(String.format("//div[contains(text(), '%s')]/parent::div//input", label)))
                .sendKeys(text);

    }
}
