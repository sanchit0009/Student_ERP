package com.student.erp.repository;

import com.student.erp.model.Attendance;
import com.student.erp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByStudent(User student);  // ✅ student is User
}
