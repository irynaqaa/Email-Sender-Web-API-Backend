package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/high-achievers")
public class HighAchievingStudentsController {
    private final HighAchievingStudentsService highAchievingStudentsService;

    @Autowired
    public HighAchievingStudentsController(HighAchievingStudentsService highAchievingStudentsService) {
        this.highAchievingStudentsService = highAchievingStudentsService;
    }

    @GetMapping
    public ResponseEntity<List<Estudiante>> getHighAchievingStudents() {
        try {
            List<Estudiante> students = highAchievingStudentsService.getHighAchievingStudents();
            return ResponseEntity.ok(students);
        } catch (NoDataFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        } catch (DatabaseConnectionException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
}