package com.example.project2;

import com.example.project2.model.*;
import com.example.project2.repository.CourseRepository;
import com.example.project2.repository.DepartmentRepository;
import com.example.project2.repository.MarksRepository;
import com.example.project2.repository.StudentRepository;
import com.example.project2.repository.AppUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
@EnableAsync
public class Project2Application {

    public static void main(String[] args) {
        SpringApplication.run(Project2Application.class, args);
    }

    @Bean
    CommandLineRunner seedData(MarksRepository marksRepo,
                               StudentRepository studentRepo,
                               DepartmentRepository deptRepo,
                               CourseRepository courseRepo,
                               AppUserRepository userRepo,
                               PasswordEncoder encoder) {
        return args -> {
            if (marksRepo.count() == 0) {
                for (int i = 1; i <= 5; i++) {
                    Marks m = new Marks();
                    m.setDescription(String.valueOf(i));
                    marksRepo.save(m);
                }
            }

            // Нормализация существующих значений оценок к диапазону 1..5
            java.util.List<Marks> allMarks = marksRepo.findAll();
            for (Marks m : allMarks) {
                String d = m.getDescription();
                if (d == null) { m.setDescription("3"); continue; }
                String nd = d.trim();
                if (nd.equalsIgnoreCase("A")) nd = "5";
                else if (nd.equalsIgnoreCase("B")) nd = "4";
                else if (nd.equalsIgnoreCase("C")) nd = "3";
                else if (nd.equalsIgnoreCase("D")) nd = "2";
                else if (nd.equalsIgnoreCase("E") || nd.equalsIgnoreCase("F")) nd = "1";
                try {
                    int val = Integer.parseInt(nd);
                    if (val < 1 || val > 5) nd = "3";
                } catch (NumberFormatException ex) {
                    nd = "3";
                }
                m.setDescription(nd);
            }
            marksRepo.saveAll(allMarks);

            if (deptRepo.count() == 0) {
                Department d1 = new Department(); d1.setName("Информатика");
                Department d2 = new Department(); d2.setName("Математика");
                deptRepo.save(d1); deptRepo.save(d2);
            }

            if (courseRepo.count() == 0) {
                Course c1 = new Course(); c1.setTitle("Алгоритмы");
                Course c2 = new Course(); c2.setTitle("Базы данных");
                Course c3 = new Course(); c3.setTitle("Сети");
                courseRepo.save(c1); courseRepo.save(c2); courseRepo.save(c3);
            }

            if (studentRepo.count() == 0) {
                Marks mark = marksRepo.findAll().stream().findFirst().orElse(null);
                Department dep = deptRepo.findAll().stream().findFirst().orElse(null);
                java.util.Set<Course> courses = new java.util.HashSet<>(courseRepo.findAll());

                for (int i = 1; i <= 5; i++) {
                    StudentModel s = new StudentModel();
                    s.setName("Студент " + i);
                    s.setEmail("student" + i + "@mail.com");
                    s.setMarks(mark);
                    s.setDepartment(dep);
                    s.setCourses(courses.stream().limit(2).collect(java.util.stream.Collectors.toSet()));
                    studentRepo.save(s);
                }
            }

            if (userRepo.count() == 0) {
                AppUser admin = new AppUser(); admin.setUsername("admin"); admin.setPasswordHash(encoder.encode("Admin@123")); admin.setRole("ADMIN");
                AppUser teacher = new AppUser(); teacher.setUsername("teacher"); teacher.setPasswordHash(encoder.encode("Teacher@123")); teacher.setRole("TEACHER");
                AppUser student = new AppUser(); student.setUsername("student"); student.setPasswordHash(encoder.encode("Student@123")); student.setRole("STUDENT");
                userRepo.save(admin); userRepo.save(teacher); userRepo.save(student);
            }
        };
    }

}
