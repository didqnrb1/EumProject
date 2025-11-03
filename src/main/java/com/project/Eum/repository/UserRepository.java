package com.project.Eum.repository;

import com.project.Eum.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
    User findByUsername(String username); // 0 1
    User findByUsernameAndPassword(String email, String password); // 0 1
}
