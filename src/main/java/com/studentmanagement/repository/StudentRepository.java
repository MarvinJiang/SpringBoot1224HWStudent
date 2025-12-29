package com.studentmanagement.repository;

import com.studentmanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
    // Spring Data JPA provides CRUD methods automatically
    // Methods like save(), findById(), findAll(), deleteById() are already implemented
}

