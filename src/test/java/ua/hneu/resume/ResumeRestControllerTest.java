package ua.hneu.resume;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import ua.hneu.resume.model.Resume;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Інтеграційні тести REST-контролера: піднімають застосунок на випадковому
 * порту й звертаються до реальних HTTP-ендпойнтів через {@link TestRestTemplate}.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ResumeRestControllerTest {

    @Autowired
    private TestRestTemplate rest;

    @Test
    void getAllReturnsOk() {
        ResponseEntity<Resume[]> response = rest.getForEntity("/api/resumes", Resume[].class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    void createReturnsCreatedWithId() {
        Resume resume = new Resume("Тестенко", "Тест", "QA-інженер", 30);
        ResponseEntity<Resume> response = rest.postForEntity("/api/resumes", resume, Resume.class);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertNotNull(response.getBody().getId());
    }
}
