package ua.hneu.resume.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.hneu.resume.model.Resume;

/**
 * Репозиторій Spring Data JPA для сутності {@link Resume}.
 *
 * <p>Це і є суть перенесення на Spring Data: замість ручної реалізації DAO з
 * {@code EntityManager} (як у лабораторній 3-4) достатньо оголосити інтерфейс —
 * усі CRUD-методи ({@code save}, {@code findById}, {@code findAll},
 * {@code deleteById} тощо) Spring Data генерує автоматично під час запуску.</p>
 */
public interface ResumeRepository extends JpaRepository<Resume, Long> {
}
