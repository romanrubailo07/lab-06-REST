package ua.hneu.resume.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ua.hneu.resume.model.Resume;
import ua.hneu.resume.service.ResumeService;

import java.util.List;

/**
 * REST-контролер для роботи з резюме. На відміну від лабораторної 5
 * (контролер MVC + Thymeleaf), цей контролер позначено {@code @RestController}
 * і він повертає дані у форматі JSON, реалізуючи CRUD через HTTP-методи
 * GET, POST, PUT та DELETE.
 */
@RestController
@RequestMapping("/api/resumes")
public class ResumeRestController {

    private final ResumeService service;

    public ResumeRestController(ResumeService service) {
        this.service = service;
    }

    /** GET /api/resumes — перелік усіх резюме. */
    @GetMapping
    public List<Resume> getAll() {
        return service.getAll();
    }

    /** GET /api/resumes/{id} — одне резюме за ідентифікатором. */
    @GetMapping("/{id}")
    public ResponseEntity<Resume> getById(@PathVariable Long id) {
        Resume resume = service.getById(id);
        return resume == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(resume);
    }

    /** POST /api/resumes — створення резюме (тіло запиту — JSON). */
    @PostMapping
    public ResponseEntity<Resume> create(@RequestBody Resume resume) {
        resume.setId(null);
        Resume saved = service.save(resume);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /** PUT /api/resumes/{id} — оновлення наявного резюме. */
    @PutMapping("/{id}")
    public ResponseEntity<Resume> update(@PathVariable Long id, @RequestBody Resume resume) {
        if (service.getById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        resume.setId(id);
        return ResponseEntity.ok(service.save(resume));
    }

    /** DELETE /api/resumes/{id} — видалення резюме. */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.getById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
