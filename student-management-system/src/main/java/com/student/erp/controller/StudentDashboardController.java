package com.student.erp.controller;

import com.student.erp.model.User;
import com.student.erp.model.Role;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StudentDashboardController {

    @GetMapping("/student/dashboard")
    public String studentDashboard(HttpSession session, Model model) {
        User loggedInUser = (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null || loggedInUser.getRole() != Role.STUDENT) {
            return "redirect:/login?error=unauthorized";
        }

        model.addAttribute("user", loggedInUser);
        return "student-dashboard"; // student-dashboard.html
    }
}
