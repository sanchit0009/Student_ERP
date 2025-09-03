package com.student.erp.controller;

import com.student.erp.model.Role;
import com.student.erp.model.User;
import com.student.erp.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public String listStudents(Model model) {
        List<User> students = userRepository.findAll()
                .stream()
                .filter(user -> user.getRole() == Role.STUDENT)
                .toList();
        model.addAttribute("students", students);
        return "student-list"; // student-list.html
    }

    @PostMapping("/add")
    public String addStudent(@RequestParam String username,
                             @RequestParam String password) {
        User student = new User();
        student.setUsername(username);
        student.setPassword(password);
        student.setRole(Role.STUDENT);
        userRepository.save(student);
        return "redirect:/students";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "redirect:/students";
    }
}
