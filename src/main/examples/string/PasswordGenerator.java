package string;

import org.apache.commons.lang.RandomStringUtils;


public class PasswordGenerator {

    public static void main(String[] args) {
        String password = RandomStringUtils.randomAlphabetic(1) + RandomStringUtils.randomAlphanumeric(7);
        System.out.println("password: " + password);
    }

}
