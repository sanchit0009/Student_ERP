package com.student.erp.controller;

import com.student.erp.model.User;
import com.student.erp.model.Role;
import com.student.erp.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    // ---------------- LOGIN ----------------
    @GetMapping("/login")
    public String showLoginPage() {
        return "login"; // looks for src/main/resources/templates/login.html
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model) {

        User user = userRepository.findByUsernameAndPassword(username, password);

        if (user == null) {
            model.addAttribute("error", "Invalid credentials!");
            return "login";
        }

        model.addAttribute("user", user);

        switch (user.getRole()) {
            case ADMIN:
                return "admin-dashboard";
            case FACULTY:
                return "faculty-dashboard";
            case STUDENT:
                return "student-dashboard";
            default:
                model.addAttribute("error", "Role not recognized!");
                return "login";
        }
    }

    // ---------------- SIGNUP ----------------
    @GetMapping("/signup")
    public String showSignupPage() {
        return "signup";
    }

    @PostMapping("/signup")
    public String signup(@RequestParam String username,
                         @RequestParam String password,
                         @RequestParam String role,
                         Model model) {

        if (userRepository.findByUsername(username) != null) {
            model.addAttribute("error", "Username already taken!");
            return "signup";
        }

        User newUser = new User();
        newUser.setUsername(username);
        newUser.setPassword(password);
        newUser.setRole(Role.valueOf(role.toUpperCase()));

        userRepository.save(newUser);

        model.addAttribute("success", "Signup successful! Please login.");
        return "login";
    }
}
