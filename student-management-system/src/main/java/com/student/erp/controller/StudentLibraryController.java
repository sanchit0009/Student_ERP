package com.student.erp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StudentLibraryController {

    // ✅ Student Library Dashboard
    @GetMapping("/student/library")
    public String dashboard(Model model) {
        model.addAttribute("activePage", "dashboard");
        return "student-library";  // student-library.html
    }

    // ✅ Issued Books Page
    @GetMapping("/student/library/issued")
    public String issuedBooks(Model model) {
        model.addAttribute("activePage", "issued");
        return "student-issued";  // student-issued.html
    }

    // ✅ History Page
    @GetMapping("/student/library/history")
    public String history(Model model) {
        model.addAttribute("activePage", "history");
        return "student-history";  // student-history.html
    }

    // ✅ Dues Page
    @GetMapping("/student/library/dues")
    public String dues(Model model) {
        model.addAttribute("activePage", "dues");
        return "student-dues";  // student-dues.html
    }
}
