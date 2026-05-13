import org.openqa.selenium.By;
import org.openqa.selenium.bidi.module.Input;
import org.testng.annotations.Test;

import static java.lang.Thread.sleep;

public class NewAccountTest extends BaseTest{

    @Test
    public void checkAddNewCustomer () {
        driver.get("https://demo.suiteondemand.com/index.php?module=Users&action=Login");
        driver.findElement(By.id("user_name")).sendKeys("will");
        driver.findElement(By.id("username_passwowrd")).sendKeys("will");
        driver.findElement(By.name("login")).click;
        driver.get("https://demo.suiteondemand.com/index.php?module=Accounts&action=EditView&return_module=Accounts&return_action=DetailView");
        driver.findElement(By.id("name")).sendkeys("test");
        driver.findElement(By.id("phone_office")).sendkeys("123456789");
        sleep(2000);// в домашке не делать, использовать явные
        new Input(driver, "Name").write("test");
        new Input(driver, "Office Phone").write("+123456789");
        new Input(driver, "Fax").write("+123456789");
        new Input(driver, "WebSite").write("www.test.ru");
    }
}
