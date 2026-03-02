package com.ashish.Email_API.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class GpaStatisticsService {
    @Autowired
    private EstudianteRepository estudianteRepository;

    public GpaStatistics calculateGpaStatistics() throws NoDataException, DatabaseException, TableNotFoundException {
        List<BigDecimal> gpaValues;
        try {
            gpaValues = estudianteRepository.findAllGpaValues();
        } catch (Exception e) {
            throw new DatabaseException("Database connection error.");
        }
        
        if (gpaValues.isEmpty()) {
            throw new NoDataException("Error: No GPA data available.");
        }

        BigDecimal minGpa = null;
        BigDecimal maxGpa = null;
        BigDecimal totalGpa = BigDecimal.ZERO;
        int gpaCount = 0;

        for (BigDecimal gpa : gpaValues) {
            if (minGpa == null || gpa.compareTo(minGpa) < 0) {
                minGpa = gpa;
            }
            if (maxGpa == null || gpa.compareTo(maxGpa) > 0) {
                maxGpa = gpa;
            }
            totalGpa = totalGpa.add(gpa);
            gpaCount++;
        }

        BigDecimal avgGpa = totalGpa.divide(BigDecimal.valueOf(gpaCount), RoundingMode.HALF_UP);
        return new GpaStatistics(minGpa, avgGpa, maxGpa);
    }
}