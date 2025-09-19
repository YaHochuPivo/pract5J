package com.example.project2.service;

import com.example.project2.model.Course;
import com.example.project2.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository repository;

    public CourseServiceImpl(CourseRepository repository) { this.repository = repository; }

    @Override
    public List<Course> findAll() { return repository.findAll(); }

    @Override
    public Course create(Course c) { return repository.save(c); }

    @Override
    public Course update(Course c) { return repository.save(c); }

    @Override
    public Course findById(Long id) { return repository.findById(id).orElse(null); }

    @Override
    public void delete(Long id) { repository.deleteById(id); }
}


