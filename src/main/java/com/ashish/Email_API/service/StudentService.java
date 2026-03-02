package com.ashish.Email_API.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.dao.DataAccessException;

import java.util.List;
import java.util.Optional;
import java.util.ArrayList;

public interface StudentService {
    Integer getStudentId(Integer id);
    Student retrieveStudentRecord(Integer student_id);
    List<String> retrieveHighAchievingStudents();
}

@Service
class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Integer getStudentId(Integer id) {
        Integer studentId = null;
        Integer temp_id = id;
        Optional<Student> student = studentRepository.findById(temp_id);
        if (!student.isPresent()) {
            throw new StudentNotFoundException("No student found with ID " + temp_id);
        }
        studentId = student.get().getId();
        return studentId;
    }

    @Override
    public Student retrieveStudentRecord(Integer student_id) {
        if (student_id == null || student_id < 0) {
            throw new IllegalArgumentException("Error: Invalid student ID.");
        }
        try {
            return studentRepository.findById(student_id).orElse(null);
        } catch (DataAccessException e) {
            throw new RuntimeException("Error retrieving student record.", e);
        }
    }

    @Override
    public List<String> retrieveHighAchievingStudents() {
        List<StudentDTO> students = studentRepository.findByPromedioGreaterThan(4.0);
        List<String> results = new ArrayList<>();
        if (students.isEmpty()) {
            return results;
        }
        for (StudentDTO student : students) {
            results.add("High-achieving student: " + student.getNombre1() + " " + student.getApellido1());
        }
        return results;
    }
}