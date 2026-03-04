package com.ashish.Email_API.service;

import java.util.List;

public class GpaStatisticsService {
    private final GpaRepository gpaRepository;

    public GpaStatisticsService(GpaRepository gpaRepository) {
        this.gpaRepository = gpaRepository;
    }

    public GpaStatistics calculateGpaStatistics() {
        Double minGpa = null;
        Double avgGpa = 0.0;
        Double maxGpa = null;
        Integer gpaCount = 0;
        long startTime = System.currentTimeMillis();

        try {
            List<Double> gpas = gpaRepository.fetchGpas();
            for (Double currentGpa : gpas) {
                if (minGpa == null || currentGpa < minGpa) {
                    minGpa = currentGpa;
                }
                if (maxGpa == null || currentGpa > maxGpa) {
                    maxGpa = currentGpa;
                }
                avgGpa += currentGpa;
                gpaCount++;
            }
            if (gpaCount > 0) {
                avgGpa /= gpaCount;
            } else {
                avgGpa = null;
            }
        } catch (Exception e) {
            logError(e);
        } finally {
            long endTime = System.currentTimeMillis();
            logExecutionTime(startTime, endTime);
        }
        return new GpaStatistics(minGpa, avgGpa, maxGpa);
    }

    private void logError(Exception e) {
        // Implementation to log errors
    }

    private void logExecutionTime(long startTime, long endTime) {
        // Implementation to log execution time
    }
}