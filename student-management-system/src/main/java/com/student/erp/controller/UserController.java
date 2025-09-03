package com.student.erp.controller;

import com.student.erp.model.User;
import com.student.erp.model.Role;
import com.student.erp.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // Create a new user
    @PostMapping("/create")
    public ResponseEntity<User> createUser(@RequestParam String username,
                                           @RequestParam String password,
                                           @RequestParam Role role) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(role);

        userRepository.save(user);
        return ResponseEntity.ok(user);
    }

    // Get all admins
    @GetMapping("/admins")
    public List<User> getAdmins() {
        return userRepository.findByRole(Role.ADMIN);
    }

    // Get all faculty
    @GetMapping("/faculty")
    public List<User> getFaculty() {
        return userRepository.findByRole(Role.FACULTY);
    }

    // Get all students
    @GetMapping("/students")
    public List<User> getStudents() {
        return userRepository.findByRole(Role.STUDENT);
    }
}
