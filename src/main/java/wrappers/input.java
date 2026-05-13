package wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class input {
    WebDriver driver;
    String label;

    public input(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void write(String text) {
        //div[contains(text(),'Name')]/parent::duv//input
        driver.findElement(By.xpath("//div[contains(text(), 'Name')]/parent::div//input")).sendKeys(text);

    }
}
