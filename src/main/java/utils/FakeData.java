package utils;

import com.github.javafaker.Faker;

import java.util.Random;


public class FakeData {
    private Faker faker;
    private Random random;
    private String[] vietnamPrefixes;
    private String prefix;
    private String phone;
    private String specialCharacters = "[^a-zA-Z0-9]";
    int min = 100;
    int max = 1000;

    public FakeData() {
        faker = new Faker();
        random = new Random();
        vietnamPrefixes = new String[]{"03", "05", "07", "08", "09"};
        String[] randomSuffixes = {"12345", "54321"};
        prefix = vietnamPrefixes[random.nextInt(vietnamPrefixes.length)];
        String suffix = randomSuffixes[random.nextInt(randomSuffixes.length)];
        String randomDigits = faker.number().digits(3);
        phone = prefix + randomDigits + suffix;
    }
    public static FakeData getData() {
        return new FakeData();
    }
    public String getUserName() {
        return faker.name().lastName().replaceAll(specialCharacters, "") + random.nextInt((max - min) + 1) + min;
    }

    public String getPassword() {
        return faker.internet().password();
    }

    public String getUserNameDisplay() {
        return faker.name().firstName().replaceAll(specialCharacters, "") +
                faker.name().lastName().replaceAll(specialCharacters, "");
    }

    public String getPhoneNumber() {
        return phone;
    }
}
