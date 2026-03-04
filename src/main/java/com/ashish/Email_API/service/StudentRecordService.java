package com.ashish.Email_API.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.ashish.Email_API.repository.StudentRecordRepository;
import com.ashish.Email_API.model.StudentRecord;

@Service
public class StudentRecordService {
    private static final Logger logger = LoggerFactory.getLogger(StudentRecordService.class);

    @Autowired
    private StudentRecordRepository studentRecordRepository;

    public StudentRecord retrieveStudentRecord(Integer studentId) {
        try {
            return studentRecordRepository.findById(studentId).orElse(null);
        } catch (Exception e) {
            logger.error("Error retrieving student record: {}", e.getMessage());
            return null;
        }
    }
}