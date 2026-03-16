package com.example.baikiemtra.controller;

import com.example.baikiemtra.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @Autowired
    private CourseRepository courseRepository;

    @GetMapping({"/", "/home"})
    public String home(Model model, @RequestParam(defaultValue = "0") int page) {
        model.addAttribute("courses", courseRepository.findAll(PageRequest.of(page, 5)));
        return "home";
    }

    @GetMapping("/search")
    public String search(@RequestParam String keyword, Model model) {
        model.addAttribute("keyword", keyword);
        model.addAttribute("results", courseRepository.findByNameContainingIgnoreCase(keyword));
        return "search";
    }
}
