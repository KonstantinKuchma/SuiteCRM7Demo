package step;

import dto.Account;
import dto.Contact;
import org.openqa.selenium.WebDriver;
import pages.NewAccountPage;
import pages.NewContactPage;

public class ContactStep {

    WebDriver driver;
    NewContactPage newContactPage;

    public ContactStep(WebDriver driver) {
        this.driver = driver;
        newContactPage = new NewContactPage(driver);
    }

    public void createContact(Contact contact) {
        newContactPage.open()
                .isPageOpened()
                .addNewContact(contact)
                .clickSave()
                .isPageOpened();
    }
}
