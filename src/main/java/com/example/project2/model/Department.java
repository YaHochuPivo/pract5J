package com.example.project2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.Collection;

@Entity
@Table(name = "departments")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Название кафедры не должно быть пустым")
    @Size(min = 2, max = 100, message = "Длина 2-100 символов")
    private String name;

    @OneToMany(mappedBy = "department", fetch = FetchType.LAZY)
    private Collection<StudentModel> students;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Collection<StudentModel> getStudents() {
        return students;
    }

    public void setStudents(Collection<StudentModel> students) {
        this.students = students;
    }
}


