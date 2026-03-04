package com.ashish.Email_API.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import com.ashish.Email_API.repository.EstudianteRepository;
import com.ashish.Email_API.exception.NoDataFoundException;
import com.ashish.Email_API.exception.DatabaseConnectionException;
import com.ashish.Email_API.model.Estudiante;

import java.util.ArrayList;
import java.util.List;

@Service
public class HighAchievingStudentsService {
    @Autowired
    private EstudianteRepository estudianteRepository;

    public List<Estudiante> getHighAchievingStudents() throws Exception {
        List<Estudiante> highAchievers = new ArrayList<>();
        try {
            List<Estudiante> students = estudianteRepository.findByPromedioGreaterThan(4.0);
            if (students.isEmpty()) {
                throw new NoDataFoundException("No high-achieving students found.");
            }
            for (Estudiante student : students) {
                System.out.println("High Achiever: " + student.getNombre1() + " " + student.getApellido1());
                highAchievers.add(student);
            }
        } catch (DataAccessException e) {
            throw new DatabaseConnectionException("Database access error", e);
        } catch (Exception e) {
            throw new Exception("An error occurred", e);
        }
        return highAchievers;
    }
}