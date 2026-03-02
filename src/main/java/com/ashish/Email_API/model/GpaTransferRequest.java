package com.ashish.Email_API.model;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

public class GpaTransferRequest {
    @NotNull
    private Integer sender_id;
    
    @NotNull
    private Integer receiver_id;
    
    @NotNull
    @DecimalMin(value = "0.01", message = "GPA amount must be positive")
    private BigDecimal gpa_amount;

    public Integer getSender_id() { 
        return sender_id; 
    }
    
    public void setSender_id(Integer sender_id) { 
        this.sender_id = sender_id; 
    }
    
    public Integer getReceiver_id() { 
        return receiver_id; 
    }
    
    public void setReceiver_id(Integer receiver_id) { 
        this.receiver_id = receiver_id; 
    }
    
    public BigDecimal getGpa_amount() { 
        return gpa_amount; 
    }
    
    public void setGpa_amount(BigDecimal gpa_amount) { 
        this.gpa_amount = gpa_amount; 
    }
}