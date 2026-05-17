package tests;

import dto.Account;
import dto.AccountFactory;
import dto.Contact;
import dto.ContactFactory;
import org.testng.annotations.Test;
import tests.base.BaseTest;

import static org.testng.AssertJUnit.assertEquals;

public class NewContactTest extends BaseTest {
    //создаем контакт при помощи билдера
    Contact contact = Contact.builder()
            .firstname("firsttest")
            .lasttname("lasttest001")
            .officephone("123456")
            .mobilephone("987456")
            .jobtitle("Testing ingeneer")
            .department("Department of testing")
            .fax("258965")
            .otheraddress("other address")
            .primaryaddress("primary address")
            .leadsource("Web Site")
            .invalid(false)
            .build();

    //создаем аккаунт с помощью фейкера
    Contact contact2 = ContactFactory.getContact("FirstName","LastName001", "Web Site", false, false);

    @Test
    public void checkAddNewContact () {
        loginStep.auth("will", "will");
        assertEquals(welcomePage.getTitle(), "Welcome to the SuiteCRM 7 Demo");
        contactStep.createContact(contact2);
        assertEquals(contactPage.getTitle(), "FIRSTNAME LASTNAME001");
    }
}
