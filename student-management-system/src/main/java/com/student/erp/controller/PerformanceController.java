package com.student.erp.controller;

import com.student.erp.model.Performance;
import com.student.erp.model.User;
import com.student.erp.model.Role;
import com.student.erp.repository.PerformanceRepository;
import com.student.erp.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/performance")
public class PerformanceController {

    @Autowired
    private PerformanceRepository performanceRepository;

    @Autowired
    private UserRepository userRepository;

    // Show all performance records (for faculty/admin)
    @GetMapping("/all")
    public String viewAllPerformance(Model model) {
        List<Performance> performances = performanceRepository.findAll();
        model.addAttribute("performances", performances);
        return "performance-list"; // performance-list.html
    }

    // Show logged-in student’s performance
    @GetMapping("/my")
    public String viewMyPerformance(@RequestParam("userId") Long userId, Model model) {
        User user = userRepository.findById(userId).orElse(null);

        if (user != null && user.getRole() == Role.STUDENT) {
            List<Performance> performances = performanceRepository.findByStudent(user);

            model.addAttribute("student", user);
            model.addAttribute("performances", performances);
            return "performance-student"; // performance-student.html
        }

        return "redirect:/login?error=unauthorized";
    }

    // Add performance (faculty only)
    @PostMapping("/add")
    public String addPerformance(@RequestParam("studentId") Long studentId,
                                 @RequestParam("subject") String subject,
                                 @RequestParam("marks") int marks) {

        User student = userRepository.findById(studentId).orElse(null);
        if (student != null && student.getRole() == Role.STUDENT) {
            Performance performance = new Performance(subject, marks, student);
            performanceRepository.save(performance);
        }

        return "redirect:/performance/all";
    }

    // Delete performance by ID
    @GetMapping("/delete/{id}")
    public String deletePerformance(@PathVariable Long id) {
        performanceRepository.deleteById(id);
        return "redirect:/performance/all";
    }
}
