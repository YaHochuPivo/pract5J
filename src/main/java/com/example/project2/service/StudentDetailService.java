package com.example.project2.service;

import com.example.project2.model.StudentDetail;
import java.util.List;

public interface StudentDetailService {
    List<StudentDetail> findAll();
    StudentDetail create(StudentDetail d);
    StudentDetail update(StudentDetail d);
    StudentDetail findById(Long id);
    void delete(Long id);
}


