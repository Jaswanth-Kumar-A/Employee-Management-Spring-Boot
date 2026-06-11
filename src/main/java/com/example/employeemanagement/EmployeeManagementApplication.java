package com.example.employeemanagement;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmployeeManagementApplication {

    public static void main(String[] args) {
        loadEnvVariables();
        SpringApplication.run(EmployeeManagementApplication.class, args);
    }

    private static void loadEnvVariables() {
        Dotenv dotenv = Dotenv.configure()
                .ignoreIfMalformed()
                .ignoreIfMissing()
                .load();

        setSystemPropertyIfPresent(dotenv, "DB_HOST");
        setSystemPropertyIfPresent(dotenv, "DB_PORT");
        setSystemPropertyIfPresent(dotenv, "DB_NAME");
        setSystemPropertyIfPresent(dotenv, "DB_USERNAME");
        setSystemPropertyIfPresent(dotenv, "DB_PASSWORD");
        setSystemPropertyIfPresent(dotenv, "SERVER_PORT");
    }

    private static void setSystemPropertyIfPresent(Dotenv dotenv, String key) {
        String value = dotenv.get(key);
        if (value != null && !value.trim().isEmpty() && System.getProperty(key) == null) {
            System.setProperty(key, value);
        }
    }
}
