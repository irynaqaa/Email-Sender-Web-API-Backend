package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping("/{id_estudiante}")
    public ResponseEntity<String> retrieveAndEvaluateStudentRecord(@PathVariable Integer id_estudiante) {
        if (id_estudiante == null || id_estudiante <= 0) {
            return ResponseEntity.badRequest().body(null);
        }
        try {
            String result = studentService.retrieveAndEvaluateStudentRecord(id_estudiante);
            return ResponseEntity.ok(result);
        } catch (StudentNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error retrieving student record");
        }
    }

    @GetMapping("/countByGPA")
    public ResponseEntity<Integer> countStudentsByGPA(@RequestParam int lower_bound, @RequestParam int upper_bound) {
        if (lower_bound > upper_bound) {
            throw new IllegalArgumentException("Invalid GPA range: lower_bound cannot be greater than upper_bound");
        }
        int count = studentService.countStudentsByGPARange(lower_bound, upper_bound);
        return ResponseEntity.ok(count);
    }
}