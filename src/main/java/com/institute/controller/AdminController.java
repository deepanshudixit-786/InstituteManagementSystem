package com.institute.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.institute.repository.StudentQueryRepository;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final StudentQueryRepository repository;

    public AdminController(StudentQueryRepository repository) {
        this.repository = repository;
    }

    // Show all queries
    @GetMapping("/queries")
    public String viewQueries(Model model) {
        model.addAttribute("queries", repository.findAll());
        return "admin-queries";
    }

    // Delete query
    @GetMapping("/delete/{id}")
public String deleteQuery(@PathVariable long id) {
    repository.deleteById(id);
    return "redirect:/admin/queries";
}

}
