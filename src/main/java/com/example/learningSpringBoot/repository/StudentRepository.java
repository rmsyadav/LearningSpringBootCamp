package com.example.learningSpringBoot.repository;

import com.example.learningSpringBoot.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity, Integer> {
    boolean existsByEmail(String email);
    // Use countByEmail to avoid Oracle "FETCH FIRST ? ROWS ONLY" bind issue generated for existsByEmail
    long countByEmail(String email);
}