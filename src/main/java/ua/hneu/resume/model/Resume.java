package ua.hneu.resume.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Сутність «Резюме» (варіант 3). Поля відображаються на таблицю {@code resume}.
 * Порівняно з лабораторною 3-4 анотації перенесено з {@code javax.persistence}
 * на {@code jakarta.persistence} (Spring Boot 3).
 */
@Entity
@Table(name = "resume")
public class Resume {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "middle_name")
    private String middleName;

    private String phone;
    private String email;
    private String specialty;
    private Integer age;

    @Column(length = 10)
    private String gender;

    private String education;

    @Column(name = "work_experience", length = 1000)
    private String workExperience;

    @Column(name = "desired_salary")
    private Integer desiredSalary;

    @Column(name = "additional_info", length = 1000)
    private String additionalInfo;

    public Resume() {
    }

    public Resume(String lastName, String firstName, String specialty, Integer age) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.specialty = specialty;
        this.age = age;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getMiddleName() { return middleName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }
    public String getWorkExperience() { return workExperience; }
    public void setWorkExperience(String workExperience) { this.workExperience = workExperience; }
    public Integer getDesiredSalary() { return desiredSalary; }
    public void setDesiredSalary(Integer desiredSalary) { this.desiredSalary = desiredSalary; }
    public String getAdditionalInfo() { return additionalInfo; }
    public void setAdditionalInfo(String additionalInfo) { this.additionalInfo = additionalInfo; }
}
