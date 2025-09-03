package com.student.erp.repository;

import com.student.erp.model.LibraryBook;
import com.student.erp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LibraryBookRepository extends JpaRepository<LibraryBook, Long> {
   // List<LibraryBook> findByIssuedTo(User user);  // ✅ matches entity
}
