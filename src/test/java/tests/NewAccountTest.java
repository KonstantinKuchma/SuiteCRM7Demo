package tests;

import dto.Account;
import dto.AccountFactory;
import org.openqa.selenium.By;
import org.testng.annotations.Test;
import tests.base.BaseTest;
import wrappers.AddressTextarea;
import wrappers.Input;
import wrappers.Select;


import static java.lang.Thread.sleep;
import static org.testng.AssertJUnit.assertEquals;

public class NewAccountTest extends BaseTest {
    //создаем аккаунт при помощи билдера
    Account account = Account.builder()
            .name("test998")
            .phone("+12345")
            .fax("+12345")
            .website("www.test.ru")
            .billingstreet("billingstreet")
            .shippingstreet("shippingstreet")
            .type("Investor")
            .industry("Banking")
            .invalid(false)
            .build();
    //создаем аккаунт с помощью фейкера
    Account account2 = AccountFactory.getAccount("TestName013", "Investor", "Banking", false, false);

    @Test
    public void checkAddNewAccount () {
        loginStep.auth("will", "will");
        assertEquals(welcomePage.getTitle(), "Welcome to the SuiteCRM 7 Demo");
        accountStep.createAccount(account);
        assertEquals(accountPage.getTitle(), "TEST998");
    }
}
