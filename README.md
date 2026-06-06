# Лабораторна робота 6 — Перенесення проєкту на Spring REST

Проєкт «Сайт реєстрації резюме» (варіант 3) перенесено на **Spring REST**:
замість контролера MVC із шаблонами (ЛР 5) реалізовано REST API на
`@RestController`, що повертає дані у форматі JSON.

## Зміни порівняно з ЛР 5

| Було (ЛР 5) | Стало (ЛР 6, REST) |
|-------------|--------------------|
| `@Controller` + Thymeleaf | `@RestController`, відповіді JSON |
| повернення імен HTML-шаблонів | `ResponseEntity<Resume>` з кодами стану |
| перегляд через HTML-сторінки | звернення через HTTP-методи (curl, браузер) |

Рівень доступу до даних (Spring Data `ResumeRepository`) і сервіс не змінились.

## Ендпойнти

| Метод | Шлях | Дія | Код успіху |
|-------|------|-----|-----------|
| GET | /api/resumes | усі резюме | 200 |
| GET | /api/resumes/{id} | одне резюме | 200 / 404 |
| POST | /api/resumes | створити | 201 |
| PUT | /api/resumes/{id} | оновити | 200 / 404 |
| DELETE | /api/resumes/{id} | видалити | 204 / 404 |

## Запуск

```bash
mvn spring-boot:run
```

- Головна сторінка з описом: http://localhost:8080/
- Список резюме (JSON): http://localhost:8080/api/resumes
- Вебконсоль бази: http://localhost:8080/h2-console

### Приклади curl

```bash
curl http://localhost:8080/api/resumes
curl -X POST http://localhost:8080/api/resumes -H "Content-Type: application/json" \
     -d "{\"lastName\":\"Бондаренко\",\"firstName\":\"Олена\",\"specialty\":\"HR\",\"age\":26}"
curl -X PUT http://localhost:8080/api/resumes/1 -H "Content-Type: application/json" \
     -d "{\"lastName\":\"Шевченко\",\"firstName\":\"Тарас\",\"desiredSalary\":90000}"
curl -X DELETE http://localhost:8080/api/resumes/2
```

## Тести
```bash
mvn test
```
