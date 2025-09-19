package com.example.project2.controller;

import com.example.project2.model.Marks;
import com.example.project2.model.StudentModel;
import com.example.project2.model.Course;
import com.example.project2.model.Department;
import com.example.project2.service.MarksService;
import com.example.project2.service.StudentService;
import com.example.project2.service.DepartmentService;
import com.example.project2.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;
import java.util.Set;


@Controller
public class StudentController {

    @Qualifier("studentServiceImpl")
    @Autowired
    private StudentService studentService;

    @Autowired
    private MarksService marksService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private CourseService courseService;

    @GetMapping("/students")
    public String getAllStudents(Model model,
                                 @RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "10") int size,
                                 @RequestParam(defaultValue = "id") String sort,
                                 @RequestParam(defaultValue = "asc") String dir,
                                 @RequestParam(required = false) String q) {
        Sort.Direction direction = dir.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sort));
        Page<StudentModel> pageResult = (q != null && !q.isBlank()) ? studentService.search(q, pageable) : studentService.findAll(pageable);

        List<Marks> marks = marksService.findAllMarks();
        List<Department> departments = departmentService.findAll();
        List<Course> courses = courseService.findAll();

        model.addAttribute("page", pageResult);
        model.addAttribute("students", pageResult.getContent());
        model.addAttribute("marks", marks);
        model.addAttribute("departments", departments);
        model.addAttribute("courses", courses);
        model.addAttribute("student", new StudentModel());
        model.addAttribute("q", q);
        model.addAttribute("sort", sort);
        model.addAttribute("dir", dir);
        return "students";
    }


    @PostMapping("/students")
    @PreAuthorize("hasRole('ADMIN')")
    public String addStudent(@Valid @ModelAttribute StudentModel student,
                             @RequestParam(value = "courseIds", required = false) List<Long> courseIds,
                             BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            List<StudentModel> students = studentService.findAllStudent();
            List<Marks> marks = marksService.findAllMarks(); // Получите все оценки
            List<Department> departments = departmentService.findAll();
            List<Course> courses = courseService.findAll();

            model.addAttribute("students", students);
            model.addAttribute("marks", marks); // Передайте оценки в модель
            model.addAttribute("departments", departments);
            model.addAttribute("courses", courses);
            model.addAttribute("student", new StudentModel()); // Передайте новый объект студента

            return "students";
        }
        if (courseIds != null && !courseIds.isEmpty()) {
            Set<Course> cs = courseIds.stream()
                    .map(courseService::findById)
                    .filter(c -> c != null)
                    .collect(java.util.stream.Collectors.toSet());
            student.setCourses(cs);
        }
        studentService.createStudent(student);
        return "redirect:/students";
    }

    @GetMapping("/students/edit/{id}")
    public String editStudent(@PathVariable Long id, Model model) {
        StudentModel student = studentService.findStudentById(id);
        model.addAttribute("student", student);
        return "editStudent";
    }

    @PostMapping("/students/update")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateStudent(@Valid @ModelAttribute StudentModel student,
                                @RequestParam(value = "courseIds", required = false) List<Long> courseIds,
                                BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            System.out.println("Validation errors: " + bindingResult.getAllErrors());
            List<StudentModel> students = studentService.findAllStudent();
            model.addAttribute("students", students);
            model.addAttribute("student", student);
            return "students";
        }
        if (courseIds != null) {
            Set<Course> cs = courseIds.stream()
                    .map(courseService::findById)
                    .filter(c -> c != null)
                    .collect(java.util.stream.Collectors.toSet());
            student.setCourses(cs);
        }
        studentService.updateStudent(student);
        return "redirect:/students";
    }

    @GetMapping("/students/delete/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public String deleteStudent(@PathVariable Long id) {
        studentService.softDeleteStudent(id);
        return "redirect:/students";
    }

    @GetMapping("/students/delete-hard/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String hardDeleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "redirect:/students";
    }
}