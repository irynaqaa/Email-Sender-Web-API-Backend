package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.ashish.Email_API.service.StudentRecordService;
import com.ashish.Email_API.model.StudentRecord;

@RestController
public class StudentRecordController {
    private static final Logger logger = LoggerFactory.getLogger(StudentRecordController.class);

    @Autowired
    private StudentRecordService studentRecordService;

    @GetMapping("/students/{studentId}")
    public ResponseEntity<?> getStudentRecord(@PathVariable Integer studentId) {
        if (studentId == null || studentId <= 0) {
            return ResponseEntity.badRequest().body("Invalid student ID provided.");
        }
        StudentRecord studentRecord = studentRecordService.retrieveStudentRecord(studentId);
        if (studentRecord == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student record not found.");
        }
        logger.info("Retrieved student record: {} {}, GPA: {}", studentRecord.getFirstName(), studentRecord.getLastName(), studentRecord.getGpa());
        return ResponseEntity.ok(studentRecord);
    }
}