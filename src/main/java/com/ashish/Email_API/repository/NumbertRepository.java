package com.ashish.Email_API.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface NumbertRepository extends JpaRepository<Numbert, Integer> {
    @Query(value = "SELECT CASE WHEN COUNT(*) > 0 THEN TRUE ELSE FALSE END FROM information_schema.tables WHERE table_name = 'numbert'", nativeQuery = true)
    boolean exists();

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO numbert (number) VALUES (:number)", nativeQuery = true)
    void insert(Integer number);

    List<Numbert> findAll();
}