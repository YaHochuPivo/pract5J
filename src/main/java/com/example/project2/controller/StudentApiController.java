package com.example.project2.controller;

import com.example.project2.model.StudentModel;
import com.example.project2.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/api/student")
@Tag(name = "Student Management", description = "Управление студентами")
public class StudentApiController {

    private final StudentService studentService;

    public StudentApiController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    @Operation(summary = "Получить всех студентов", description = "Возвращает пагинированный список студентов с возможностью поиска и сортировки")
    public Page<StudentModel> getAllStudents(
            @Parameter(description = "Номер страницы") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Размер страницы") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Поле для сортировки") @RequestParam(defaultValue = "id") String sort,
            @Parameter(description = "Направление сортировки") @RequestParam(defaultValue = "asc") String dir,
            @Parameter(description = "Поисковый запрос") @RequestParam(required = false) String q) {
        Sort.Direction direction = dir.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sort));
        return (q != null && !q.isBlank()) ? studentService.search(q, pageable) : studentService.findAll(pageable);
    }

    @PostMapping
    @Operation(summary = "Создать студента", description = "Создает нового студента")
    public StudentModel createStudent(@RequestBody StudentModel student) {
        return studentService.createStudent(student);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить студента", description = "Удаляет студента (мягко или физически)")
    public void deleteStudent(
            @Parameter(description = "ID студента") @PathVariable Long id, 
            @Parameter(description = "Физическое удаление") @RequestParam(defaultValue = "false") boolean hard) {
         if (hard) studentService.deleteStudent(id); else studentService.softDeleteStudent(id);
    }
}
