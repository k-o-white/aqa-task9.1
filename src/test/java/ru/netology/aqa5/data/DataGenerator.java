package ru.netology.aqa5.data;

import com.github.javafaker.Faker;
import lombok.Value;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DataGenerator {
    private static final Faker faker = new Faker(new Locale("ru"));

    private DataGenerator() {}

    public static String generateDate(int days) {
        return LocalDate.now().plusDays(days).format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
    }

    public static UserInfo generateUser() {
        return new UserInfo(generateCity(), generateName(), generatePhone());
    }

    private static String generateCity() {
        return faker.options().option(
                "Тула",
                "Москва",
                "Санкт-Петербург",
                "Калуга",
                "Краснодар",
                "Екатеринбург"
        );
    }

    private static String generateName() {
        return faker.name().fullName();
    }

    private static String generatePhone() {
        return String.valueOf(faker.phoneNumber());
    }

    public static class Registration {
        private Registration() {}

        public static UserInfo generateUser() {
            return new UserInfo(generateCity(), generateName(), generatePhone());
        }
    }

    @Value
    public static class UserInfo {
        String city;
        String name;
        String phone;
    }
}