package com.backend.WeColab.repository;

import com.backend.WeColab.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    // REMOVED a redeclared `findById(Long id)` that returned `User` instead of
    // Optional<User> — it conflicted with JpaRepository's inherited findById
    // (incompatible return type) and is also unnecessary: JpaRepository<User, Long>
    // already provides a correctly-typed findById for free.

}
