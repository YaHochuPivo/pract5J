package com.example.project2.service;

import com.example.project2.model.Department;
import com.example.project2.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository repository;

    public DepartmentServiceImpl(DepartmentRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Department> findAll() { return repository.findAll(); }

    @Override
    public Department create(Department d) { return repository.save(d); }

    @Override
    public Department update(Department d) { return repository.save(d); }

    @Override
    public Department findById(Long id) { return repository.findById(id).orElse(null); }

    @Override
    public void delete(Long id) { repository.deleteById(id); }
}


