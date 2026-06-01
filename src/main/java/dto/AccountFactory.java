package dto;

import com.github.javafaker.Faker;

public class AccountFactory {

    public static Account getAccount(String name, String type, String industry, Boolean optedOut, Boolean invalid) {
        Faker faker = new Faker();
        return new Account(name, faker.phoneNumber().phoneNumber(), faker.phoneNumber().phoneNumber(),
                faker.internet().url(), faker.address().streetAddress(),
                faker.address().streetAddress(), type, industry, faker.address().city(), faker.address().state(),
                faker.address().zipCode(), faker.address().country(), faker.harryPotter().location(), false, false);
    }
}
