package com.example.baikiemtra.repository;

import com.example.baikiemtra.entity.Enrollment;
import com.example.baikiemtra.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    List<Enrollment> findByStudent(Student student);

    @Transactional
    void deleteByCourseId(Long courseId);

}