package string;


import org.apache.commons.lang3.RandomStringUtils;

public class PasswordGenerator {

    static void main(String[] args) {
        String password = RandomStringUtils.randomAlphabetic(1) + RandomStringUtils.randomAlphanumeric(7);
        System.out.println("password: " + password);
    }

}
