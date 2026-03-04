package com.ashish.Email_API.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    private static final BigDecimal THRESHOLD_1 = new BigDecimal("1");
    private static final BigDecimal THRESHOLD_2 = new BigDecimal("2");

    public String retrieveAndEvaluateStudentRecord(Integer id_estudiante) {
        Optional<Student> optionalEstudiante = studentRepository.findById(id_estudiante);
        if (!optionalEstudiante.isPresent()) {
            throw new StudentNotFoundException("Student not found");
        }
        Student estudiante = optionalEstudiante.get();
        String message;
        if (estudiante.getPromedio().compareTo(BigDecimal.ZERO) >= 0 && estudiante.getPromedio().compareTo(THRESHOLD_1) <= 0) {
            message = "Upps";
        } else if (estudiante.getPromedio().compareTo(THRESHOLD_1) > 0 && estudiante.getPromedio().compareTo(THRESHOLD_2) <= 0) {
            message = "Ouch";
        } else if (estudiante.getPromedio().compareTo(THRESHOLD_2) > 0) {
            message = "Common";
        } else {
            message = "N/A";
        }
        System.out.println("Student: " + estudiante.getNombre1() + ", Performance: " + message);
        return message;
    }

    public StudentRecord retrieveStudentById(Integer student_id) {
        if (student_id == null || student_id <= 0) {
            return null;
        }
        try {
            return studentRepository.findById(student_id).orElse(null);
        } catch (Exception e) {
            System.out.println("An error occurred while retrieving the student record: " + e.getMessage());
            return null;
        }
    }

    public int countStudentsByGPARange(int lower_bound, int upper_bound) {
        if (lower_bound > upper_bound) {
            throw new IllegalArgumentException("Invalid GPA range: lower_bound cannot be greater than upper_bound");
        }
        int count = 0;
        try {
            count = studentRepository.countByGPA(lower_bound, upper_bound);
            System.out.println("Counting students with GPA between " + lower_bound + " and " + upper_bound + ": Count = " + count);
        } catch (Exception e) {
            System.err.println("Database connection issue: " + e.getMessage());
            throw new RuntimeException("Database connection issue");
        }
        return count;
    }
}