package com.ashish.Email_API.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface StudentRecordRepository extends JpaRepository<StudentRecord, Integer> {
    Optional<StudentRecord> findById(Integer id);
}