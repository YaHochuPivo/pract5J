package com.example.project2.controller;

import com.example.project2.model.StudentModel;
import com.example.project2.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/v1/api/async")
@Tag(name = "Async Operations", description = "Асинхронные операции для улучшения производительности")
public class AsyncApiController {

    private final StudentService studentService;

    public AsyncApiController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/students")
    @Operation(summary = "Асинхронное создание студента", description = "Создает студента асинхронно для улучшения производительности")
    public CompletableFuture<ResponseEntity<StudentModel>> createStudentAsync(@RequestBody StudentModel student) {
        return studentService.createStudentAsync(student)
                .thenApply(ResponseEntity::ok)
                .exceptionally(throwable -> ResponseEntity.badRequest().build());
    }

    @GetMapping("/students")
    @Operation(summary = "Асинхронное получение всех студентов", description = "Получает всех студентов асинхронно")
    public CompletableFuture<ResponseEntity<List<StudentModel>>> getAllStudentsAsync() {
        return studentService.findAllStudentsAsync()
                .thenApply(ResponseEntity::ok)
                .exceptionally(throwable -> ResponseEntity.badRequest().build());
    }
}
