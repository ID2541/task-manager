package com.taskmanager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordChecker {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        // Password originale in chiaro
        String rawPassword = "password";

        // Password criptata (quella nel tuo init.sql)
        String encodedPassword = "$2a$10$UqUeWn/.2rqJ3TZq3cTSqOkwvCkUQ0tiMHDN1LGb84y0sRT4GB8Pa\n";

        boolean matches = encoder.matches(rawPassword, encodedPassword);

        System.out.println("Password corretta? " + matches);
    }
}
