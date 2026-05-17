package dto;

import com.github.javafaker.Faker;

public class ContactFactory {

    public static Contact getContact(String firsttname, String lasttname, String leadsource, Boolean optedOut, Boolean invalid) {
        Faker faker = new Faker();
        return new Contact(firsttname, lasttname, faker.phoneNumber().phoneNumber(), faker.phoneNumber().phoneNumber(),
                faker.job().title(), faker.job().position(), faker.phoneNumber().phoneNumber(), faker.address().streetAddress(),
                faker.address().streetAddress(), leadsource, faker.address().city(), faker.address().state(),
                faker.address().zipCode(), faker.address().country(), faker.harryPotter().location(), false, false);
    }
}
