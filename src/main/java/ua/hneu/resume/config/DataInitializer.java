package ua.hneu.resume.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ua.hneu.resume.model.Resume;
import ua.hneu.resume.repository.ResumeRepository;

/**
 * Наповнює базу кількома прикладами резюме при старті, якщо вона порожня,
 * щоб список одразу містив дані для демонстрації.
 */
@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner seedData(ResumeRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            Resume r1 = new Resume("Шевченко", "Тарас", "Java-розробник", 28);
            r1.setMiddleName("Григорович");
            r1.setPhone("+380501112233");
            r1.setEmail("t.shevchenko@example.com");
            r1.setGender("чоловіча");
            r1.setEducation("вища");
            r1.setWorkExperience("3 роки backend-розробки");
            r1.setDesiredSalary(60000);
            repository.save(r1);

            Resume r2 = new Resume("Леся", "Українка", "Технічний письменник", 31);
            r2.setPhone("+380671234567");
            r2.setEmail("l.ukrainka@example.com");
            r2.setGender("жіноча");
            r2.setEducation("вища");
            r2.setWorkExperience("5 років технічної документації");
            r2.setDesiredSalary(45000);
            repository.save(r2);
        };
    }
}
