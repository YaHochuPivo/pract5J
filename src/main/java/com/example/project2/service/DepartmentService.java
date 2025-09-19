package com.example.project2.service;

import com.example.project2.model.Department;
import java.util.List;

public interface DepartmentService {
    List<Department> findAll();
    Department create(Department d);
    Department update(Department d);
    Department findById(Long id);
    void delete(Long id);
}


