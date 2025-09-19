package com.example.project2.service;

import com.example.project2.model.Course;
import java.util.List;

public interface CourseService {
    List<Course> findAll();
    Course create(Course c);
    Course update(Course c);
    Course findById(Long id);
    void delete(Long id);
}


