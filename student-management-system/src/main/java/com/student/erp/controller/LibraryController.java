package com.student.erp.controller;

import com.student.erp.model.User;
import com.student.erp.model.Role;
import com.student.erp.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LibraryController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/library")
    public String libraryDashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {
            return "redirect:/login";
        }

        if (user.getRole() == Role.STUDENT) {
            return "student-library"; // student-library.html
        } else if (user.getRole() == Role.FACULTY) {
            return "faculty-library"; // faculty-library.html
        } else if (user.getRole() == Role.ADMIN) {
            return "admin-library";   // admin-library.html
        }

        return "error"; // fallback
    }
}
