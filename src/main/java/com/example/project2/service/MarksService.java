package com.example.project2.service;

import com.example.project2.model.Marks;
import com.example.project2.model.StudentModel;

import java.util.List;

public interface MarksService {
    List<Marks> findAllMarks();
    Marks createMarks(Marks marks);
    Marks updateMarks(Marks marks);
    Marks findMarksbyId(Long id);
    void deleteMarks(Long id);
}
