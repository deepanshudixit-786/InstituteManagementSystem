package com.institute.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.institute.repository.StudentQueryRepository;
import com.institute.model.StudentQuery;

@Controller
public class StudentController {

    private final StudentQueryRepository repository;

    // Constructor Injection
    public StudentController(StudentQueryRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/query")
    public String showForm() {
        return "student-query";
    }

    @PostMapping("/submitQuery")
    public String submitForm(@ModelAttribute StudentQuery studentQuery) {

        System.out.println("🔥 CONTROLLER HIT 🔥");
        System.out.println("Name: " + studentQuery.getName());

        repository.save(studentQuery);

        return "success";
    }
}
