package com.institute.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.institute.repository.UserRepository;
import com.institute.model.User;

@Controller
public class LoginController {

    private final UserRepository repository;

    public LoginController(UserRepository repository){
        this.repository = repository;
    }

    @GetMapping("/login")
    public String loginPage(){
        return "login";
    }

    @PostMapping("/login")
    public String login(String username, String password, Model model){

        User user = repository.findByUsernameAndPassword(username, password);

        if(user == null){
            return "login";
        }

        if(user.getRole().equals("ADMIN")){
            return "redirect:/admin/queries";
        }

        model.addAttribute("student", user);
            return "student-dashboard";
    }
}