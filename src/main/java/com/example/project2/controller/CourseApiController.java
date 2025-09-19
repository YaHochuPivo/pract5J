package com.example.project2.controller;

import com.example.project2.model.Course;
import com.example.project2.service.CourseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/api/courses")
public class CourseApiController {

    private final CourseService service;

    public CourseApiController(CourseService service) { this.service = service; }

    @GetMapping
    public List<Course> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public Course one(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    public Course create(@RequestBody Course d) { return service.create(d); }

    @PutMapping("/{id}")
    public Course update(@PathVariable Long id, @RequestBody Course d) { d.setId(id); return service.update(d); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}


