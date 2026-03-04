package com.ashish.Email_API.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "execution_timing_log")
public class ExecutionTimingLog {
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "execution_duration")
    private Integer executionDuration;

    public ExecutionTimingLog() {}

    public ExecutionTimingLog(LocalDateTime createdAt, Integer executionDuration) {
        this.createdAt = createdAt;
        this.executionDuration = executionDuration;
    }

    public LocalDateTime getCreatedAt() { 
        return createdAt; 
    }

    public void setCreatedAt(LocalDateTime createdAt) { 
        this.createdAt = createdAt; 
    }

    public Integer getExecutionDuration() { 
        return executionDuration; 
    }

    public void setExecutionDuration(Integer executionDuration) { 
        this.executionDuration = executionDuration; 
    }
}