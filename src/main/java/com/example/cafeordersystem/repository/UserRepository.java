package com.example.cafeordersystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.cafeordersystem.entity.User;
import com.example.cafeordersystem.type.UserRole;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);

    long countByRole(UserRole role);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}
