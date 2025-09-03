package com.student.erp.repository;

import com.student.erp.model.LibraryRecord;
import com.student.erp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LibraryRecordRepository extends JpaRepository<LibraryRecord, Long> {
    List<LibraryRecord> findByUser(User user);  // ✅ correct way
}
