package com.ashish.Email_API.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Integer> {
    List<Student> findByPromedioGreaterThan(Double promedio);
}