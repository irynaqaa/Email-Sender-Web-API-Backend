package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class HighAchievingStudentsController {
    @Autowired
    private StudentService studentService;

    @GetMapping("/high-achievers")
    public ResponseEntity<List<StudentDTO>> getHighAchievingStudents() {
        List<StudentDTO> students = studentService.retrieveHighAchievingStudents();
        if (students.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(students);
    }
}