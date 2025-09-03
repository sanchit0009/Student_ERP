package com.student.erp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FacultyLibraryController {

    @GetMapping("/faculty/library")
    public String dashboard(Model model) {
        model.addAttribute("activePage", "library-dashboard");
        return "faculty-library"; // faculty-library.html
    }

    @GetMapping("/faculty/library/manage")
    public String manageBooks(Model model) {
        model.addAttribute("activePage", "manage");
        return "manage-books"; // manage-books.html
    }

    @GetMapping("/faculty/library/issued")
    public String issuedBooks(Model model) {
        model.addAttribute("activePage", "issued");
        return "issued-list"; // issued-list.html
    }

    @GetMapping("/faculty/library/not-returned")
    public String notReturned(Model model) {
        model.addAttribute("activePage", "notReturned");
        return "not-returned"; // not-returned.html
    }
}
