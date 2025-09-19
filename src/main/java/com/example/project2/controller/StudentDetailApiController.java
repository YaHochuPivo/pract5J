package com.example.project2.controller;

import com.example.project2.model.StudentDetail;
import com.example.project2.service.StudentDetailService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/api/student-details")
public class StudentDetailApiController {

    private final StudentDetailService service;

    public StudentDetailApiController(StudentDetailService service) { this.service = service; }

    @GetMapping
    public List<StudentDetail> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public StudentDetail one(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    public StudentDetail create(@RequestBody StudentDetail d) { return service.create(d); }

    @PutMapping("/{id}")
    public StudentDetail update(@PathVariable Long id, @RequestBody StudentDetail d) { d.setId(id); return service.update(d); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}


