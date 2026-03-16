package com.example.baikiemtra.controller;

import com.example.baikiemtra.entity.Enrollment;
import com.example.baikiemtra.entity.Student;
import com.example.baikiemtra.repository.CourseRepository;
import com.example.baikiemtra.repository.EnrollmentRepository;
import com.example.baikiemtra.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
public class EnrollController {

    @Autowired EnrollmentRepository enrollmentRepository;
    @Autowired CourseRepository courseRepository;
    @Autowired StudentRepository studentRepository;

    @PostMapping("/enroll/{courseId}")
    public String enroll(@PathVariable Long courseId,
                         @AuthenticationPrincipal UserDetails userDetails) {
        Student student = studentRepository.findByUsername(userDetails.getUsername());
        Enrollment e = new Enrollment();
        e.setStudent(student);
        e.setCourse(courseRepository.findById(courseId).orElseThrow());
        e.setEnrollDate(LocalDate.now());
        enrollmentRepository.save(e);
        return "redirect:/home";
    }

    @GetMapping("/my-courses")
    public String myCourses(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        Student student = studentRepository.findByUsername(userDetails.getUsername());
        model.addAttribute("enrollments", enrollmentRepository.findByStudent(student));
        return "my-courses";
    }
}
