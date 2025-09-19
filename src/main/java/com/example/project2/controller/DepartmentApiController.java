package com.example.project2.controller;

import com.example.project2.model.Department;
import com.example.project2.service.DepartmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/api/departments")
public class DepartmentApiController {

    private final DepartmentService service;

    public DepartmentApiController(DepartmentService service) { this.service = service; }

    @GetMapping
    public List<Department> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public Department one(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    public Department create(@RequestBody Department d) { return service.create(d); }

    @PutMapping("/{id}")
    public Department update(@PathVariable Long id, @RequestBody Department d) { d.setId(id); return service.update(d); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}


