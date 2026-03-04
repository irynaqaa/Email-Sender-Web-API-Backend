package com.ashish.Email_API.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    Optional<Student> findById(Integer id_estudiante);
    
    @Query("SELECT COUNT(s) FROM Student s WHERE s.promedio >= :lower_bound AND s.promedio <= :upper_bound")
    int countByGPA(@Param("lower_bound") int lower_bound, @Param("upper_bound") int upper_bound);
}

@Repository
public interface StudentRecordRepository extends JpaRepository<StudentRecord, Integer> {
    Optional<StudentRecord> findById(Integer student_id);
}