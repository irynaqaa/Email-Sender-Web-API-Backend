package com.ashish.Email_API.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

@Service
public class GpaCalculationService {
    private static final Logger logger = LoggerFactory.getLogger(GpaCalculationService.class);

    @Autowired
    private EstudianteRepository estudianteRepository;

    public void calculateTotalGPA() {
        double total = 0;
        String res;
        List<Estudiante> estudiantes = estudianteRepository.findAll();
        if (estudiantes.isEmpty()) {
            logger.info("No students found.");
            return;
        }
        for (Estudiante estudiante : estudiantes) {
            total += estudiante.getPromedio();
        }
        if (total > 100) {
            res = "ok";
        } else if (total > 50 && total <= 100) {
            res = "kind";
        } else {
            res = "yes";
        }
        logger.info("Total GPA: " + total + ", Category: " + res);
    }
}