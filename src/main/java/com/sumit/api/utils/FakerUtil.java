package com.sumit.api.utils;

import com.github.javafaker.Faker;

public class FakerUtil {

    private static final Faker faker = new Faker();

    public static String getEmail() {
        return faker.internet().safeEmailAddress();
    }

    public static String getPassword() {
        return faker.internet().password();
    }
}