package com.student.erp.repository;

import com.student.erp.model.Performance;
import com.student.erp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PerformanceRepository extends JpaRepository<Performance, Long> {
    List<Performance> findByStudent(User student);  // ✅ student is User
}
