package com.mslr.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mslr.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
