package wrappers;

import org.openqa.selenium.WebDriver;

public class AddressTextarea {

    WebDriver driver;
    String addressLabel;
    String label;

    public AddressTextarea(WebDriver driver, String addressLabel, String label) {
        this.driver = driver;
        this.addressLabel = addressLabel;
        this.label = label;
    }

    public void write(String text) {

    }



}
