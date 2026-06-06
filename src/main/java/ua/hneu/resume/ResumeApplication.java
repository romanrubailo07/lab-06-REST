package ua.hneu.resume;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Головний клас застосунку Spring Boot. Запускає вбудований вебсервер
 * і автоматично налаштовує Spring Data JPA, Spring MVC та Thymeleaf.
 */
@SpringBootApplication
public class ResumeApplication {

    public static void main(String[] args) {
        SpringApplication.run(ResumeApplication.class, args);
    }
}
