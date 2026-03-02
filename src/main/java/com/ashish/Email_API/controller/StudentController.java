package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Collections;

@RestController
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping("/students/{id}")
    public ResponseEntity<Integer> retrieveStudentId(@PathVariable Integer id) {
        Integer studentId = studentService.getStudentId(id);
        return ResponseEntity.ok(studentId);
    }

    @GetMapping("/students/{student_id}")
    public ResponseEntity<?> retrieveStudentRecord(@PathVariable Integer student_id) {
        if (student_id == null || student_id < 0) {
            return ResponseEntity.badRequest().body("Error: Invalid student ID.");
        }
        Student student = studentService.retrieveStudentRecord(student_id);
        if (student == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error: Student not found.");
        }
        return ResponseEntity.ok(student);
    }

    @GetMapping("/high-achieving-students")
    public ResponseEntity<List<String>> getHighAchievingStudents() {
        List<String> results = studentService.retrieveHighAchievingStudents();
        if (results.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.singletonList("No high-achieving students found."));
        }
        return ResponseEntity.ok(results);
    }
}