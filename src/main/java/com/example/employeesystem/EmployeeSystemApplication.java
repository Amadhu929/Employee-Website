package com.example.employeesystem;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EmployeeSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmployeeSystemApplication.class, args);
    }

    @Bean
    CommandLineRunner loadSampleEmployees(EmployeeRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Employee("Alice Johnson", "alice@example.com", "Engineering"));
                repository.save(new Employee("Brian Lee", "brian@example.com", "Finance"));
                repository.save(new Employee("Carla Smith", "carla@example.com", "Human Resources"));
            }
        };
    }
}
