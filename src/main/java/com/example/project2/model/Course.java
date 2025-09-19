package com.example.project2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.Collection;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Название курса не должно быть пустым")
    @Size(min = 2, max = 100)
    private String title;

    @ManyToMany(mappedBy = "courses")
    private Collection<StudentModel> students;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Collection<StudentModel> getStudents() { return students; }
    public void setStudents(Collection<StudentModel> students) { this.students = students; }
}


