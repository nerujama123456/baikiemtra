package com.example.baikiemtra.config;

import com.example.baikiemtra.entity.Role;
import com.example.baikiemtra.entity.Student;
import com.example.baikiemtra.repository.RoleRepository;
import com.example.baikiemtra.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(StudentRepository studentRepo,
                               RoleRepository roleRepo,
                               PasswordEncoder encoder) {
        return args -> {
            // Tạo roles nếu chưa có
            Role adminRole = roleRepo.findByName("ADMIN");
            if (adminRole == null) {
                adminRole = roleRepo.save(new Role(null, "ADMIN"));
            }

            Role studentRole = roleRepo.findByName("STUDENT");
            if (studentRole == null) {
                studentRole = roleRepo.save(new Role(null, "STUDENT"));
            }

            // Tạo tài khoản admin nếu chưa có
            if (studentRepo.findByUsername("admin") == null) {
                Student admin = new Student();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin123"));
                admin.setEmail("admin@example.com");
                admin.setRoles(Set.of(adminRole));
                studentRepo.save(admin);
                System.out.println(">>> Admin account created: admin / admin123");
            }
        };
    }
}
