package ua.hneu.resume.service;

import org.springframework.stereotype.Service;
import ua.hneu.resume.model.Resume;
import ua.hneu.resume.repository.ResumeRepository;

import java.util.List;

/**
 * Шар бізнес-логіки. Делегує операції репозиторію {@link ResumeRepository}.
 */
@Service
public class ResumeService {

    private final ResumeRepository repository;

    public ResumeService(ResumeRepository repository) {
        this.repository = repository;
    }

    public List<Resume> getAll() {
        return repository.findAll();
    }

    public Resume getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Resume save(Resume resume) {
        return repository.save(resume);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
