package com.example.baikiemtra.controller;

import com.example.baikiemtra.entity.Role;
import com.example.baikiemtra.entity.Student;
import com.example.baikiemtra.repository.RoleRepository;
import com.example.baikiemtra.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@Controller
public class AuthController {

    @Autowired StudentRepository studentRepository;
    @Autowired RoleRepository roleRepository;
    @Autowired PasswordEncoder passwordEncoder;

    @GetMapping("/register")
    public String registerPage() { return "register"; }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String email) {
        Role studentRole = roleRepository.findByName("STUDENT");
        if (studentRole == null) {
            studentRole = new Role();
            studentRole.setName("STUDENT");
            studentRole = roleRepository.save(studentRole);
        }
        Student s = new Student();
        s.setUsername(username);
        s.setPassword(passwordEncoder.encode(password));
        s.setEmail(email);
        s.setRoles(Set.of(studentRole));
        studentRepository.save(s);
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() { return "login"; }
}
