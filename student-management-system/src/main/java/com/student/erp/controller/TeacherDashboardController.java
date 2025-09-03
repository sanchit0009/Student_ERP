package com.student.erp.controller;

import com.student.erp.model.Role;
import com.student.erp.model.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/teacher")
public class TeacherDashboardController {

    @GetMapping("/dashboard")
    public String getTeacherDashboard(@RequestParam Role role) {
        if (role == Role.FACULTY) {   // ✅ use FACULTY instead of TEACHER
            return "Teacher Dashboard Data";
        }
        return "Access Denied!";
    }
}
