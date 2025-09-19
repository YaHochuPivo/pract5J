package com.example.project2.repository;

import com.example.project2.model.StudentModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface StudentRepository extends JpaRepository<StudentModel, Long> {
    Page<StudentModel> findAllByDeletedFalse(Pageable pageable);

    @Query("select s from StudentModel s where s.deleted=false and (lower(s.name) like lower(concat('%', :query, '%')) or lower(s.email) like lower(concat('%', :query, '%')))")
    Page<StudentModel> searchActive(String query, Pageable pageable);
}
