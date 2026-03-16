package com.example.baikiemtra.repository;

import com.example.baikiemtra.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Student findByUsername(String username);

}