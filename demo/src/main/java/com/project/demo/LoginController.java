package com.project.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    @GetMapping("/")
    public String home() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model) {

        if(username.equals("admin") && password.equals("1234")) {
            model.addAttribute("message", "Login Successful");
        } else {
            model.addAttribute("message", "Invalid Username or Password");
        }

        return "result";
    }
}