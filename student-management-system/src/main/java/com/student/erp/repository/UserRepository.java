package com.student.erp.repository;

import com.student.erp.model.User;
import com.student.erp.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsernameAndPassword(String username, String password);

    // Find user by username only (needed for AuthController)
    User findByUsername(String username);

    // ✅ Get all users with a given role
    List<User> findByRole(Role role);
}
