package com.ashish.Email_API.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.math.BigDecimal;

@Service
public class GpaTransferService {
    private static final Logger logger = LoggerFactory.getLogger(GpaTransferService.class);
    
    @Autowired
    private EstudianteRepository estudianteRepository;

    @Transactional
    public String transferGPA(Integer sender_id, Integer receiver_id, BigDecimal gpa_amount) {
        if (!isValidStudent(sender_id)) {
            return "Error: Invalid sender ID";
        }
        if (!isValidStudent(receiver_id)) {
            return "Error: Invalid receiver ID";
        }
        if (gpa_amount.compareTo(BigDecimal.ZERO) <= 0) {
            return "Error: GPA amount must be positive";
        }
        
        BigDecimal current_sender_gpa = estudianteRepository.findGpaById(sender_id);
        BigDecimal current_receiver_gpa = estudianteRepository.findGpaById(receiver_id);
        
        if (current_sender_gpa.compareTo(gpa_amount) < 0) {
            return "Error: Insufficient GPA for transfer";
        }
        
        try {
            estudianteRepository.updateGpa(sender_id, current_sender_gpa.subtract(gpa_amount));
            estudianteRepository.updateGpa(receiver_id, current_receiver_gpa.add(gpa_amount));
            logger.info("Success: GPA transferred from {} to {} by amount {}", sender_id, receiver_id, gpa_amount);
            return "Success: GPA transferred successfully";
        } catch (Exception e) {
            logger.error("Error during GPA transfer: {}", e.getMessage());
            throw e;
        }
    }

    private boolean isValidStudent(Integer studentId) {
        return estudianteRepository.existsById(studentId);
    }
}