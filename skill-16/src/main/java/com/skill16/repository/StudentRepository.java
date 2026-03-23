package com.skill16.repository;

import com.skill16.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Student Repository interface for database operations.
 * Extends JpaRepository to provide CRUD operations.
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    /**
     * Find a student by email address.
     */
    Optional<Student> findByEmail(String email);

}
