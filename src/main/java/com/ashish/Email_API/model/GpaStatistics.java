package com.ashish.Email_API.model;

import java.math.BigDecimal;

public class GpaStatistics {
    private BigDecimal minGpa;
    private BigDecimal avgGpa;
    private BigDecimal maxGpa;

    public GpaStatistics(BigDecimal minGpa, BigDecimal avgGpa, BigDecimal maxGpa) {
        this.minGpa = minGpa;
        this.avgGpa = avgGpa;
        this.maxGpa = maxGpa;
    }

    public BigDecimal getMinGpa() {
        return minGpa;
    }

    public BigDecimal getAvgGpa() {
        return avgGpa;
    }

    public BigDecimal getMaxGpa() {
        return maxGpa;
    }
}