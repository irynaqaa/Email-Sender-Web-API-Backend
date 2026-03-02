package com.ashish.Email_API.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Column;
import javax.persistence.Convert;
import java.time.LocalDateTime;
import java.time.Duration;

@Entity
public class TimeLog {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime initialTime;

    @Column(nullable = false)
    private LocalDateTime finalTime;

    @Column(nullable = false)
    @Convert(converter = DurationConverter.class)
    private Duration elapsedTime;

    public TimeLog() {}

    public TimeLog(LocalDateTime initialTime, LocalDateTime finalTime, Duration elapsedTime) {
        this.initialTime = initialTime;
        this.finalTime = finalTime;
        this.elapsedTime = elapsedTime;
    }

    public LocalDateTime getInitialTime() {
        return initialTime;
    }

    public void setInitialTime(LocalDateTime initialTime) {
        this.initialTime = initialTime;
    }

    public LocalDateTime getFinalTime() {
        return finalTime;
    }

    public void setFinalTime(LocalDateTime finalTime) {
        this.finalTime = finalTime;
    }

    public Duration getElapsedTime() {
        return elapsedTime;
    }

    public void setElapsedTime(Duration elapsedTime) {
        this.elapsedTime = elapsedTime;
    }

    @Override
    public String toString() {
        return "TimeLog [initialTime=" + initialTime + ", finalTime=" + finalTime + ", elapsedTime=" + elapsedTime + "]";
    }
}