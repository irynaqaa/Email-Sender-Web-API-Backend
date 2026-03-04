package com.ashish.Email_API.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NumbertRepository extends JpaRepository<Numbert, Long> {
}