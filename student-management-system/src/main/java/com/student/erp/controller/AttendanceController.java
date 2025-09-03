package com.student.erp.controller;

import com.student.erp.model.Attendance;
import com.student.erp.model.User;
import com.student.erp.model.Role;
import com.student.erp.repository.AttendanceRepository;
import com.student.erp.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private UserRepository userRepository;

    // Show all attendance records (faculty/admin)
    @GetMapping("/all")
    public String viewAllAttendance(Model model) {
        List<Attendance> attendanceList = attendanceRepository.findAll();
        model.addAttribute("attendanceList", attendanceList);
        return "attendance-list"; // attendance-list.html
    }

    // Show logged-in student’s attendance
    @GetMapping("/my")
    public String viewMyAttendance(@RequestParam("userId") Long userId, Model model) {
        User student = userRepository.findById(userId).orElse(null);

        if (student != null && student.getRole() == Role.STUDENT) {
            List<Attendance> attendanceList = attendanceRepository.findByStudent(student);
            model.addAttribute("student", student);
            model.addAttribute("attendanceList", attendanceList);
            return "attendance-student"; // attendance-student.html
        }

        return "redirect:/login?error=unauthorized";
    }

    // Add attendance
    @PostMapping("/add")
    public String addAttendance(@RequestParam("studentId") Long studentId,
                                @RequestParam("status") String status) {

        User student = userRepository.findById(studentId).orElse(null);
        if (student != null && student.getRole() == Role.STUDENT) {
            Attendance attendance = new Attendance(student, LocalDate.now(), status);
            attendanceRepository.save(attendance);
        }

        return "redirect:/attendance/all";
    }
}
