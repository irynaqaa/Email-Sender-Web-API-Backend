package com.ashish.Email_API.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
public class GpaTransferService {
    @Autowired
    private StudentRepository studentRepository;
    
    @Transactional
    public String transferGpa(Integer senderId, Integer receiverId, Double amount) {
        if (amount <= 0) {
            return "Error: Transfer amount must be positive.";
        }
        
        Double senderGPA = studentRepository.findGPAById(senderId);
        Double receiverGPA = studentRepository.findGPAById(receiverId);
        
        if (senderGPA == null || receiverGPA == null) {
            return "Error: One or both student IDs do not exist.";
        }
        
        if (senderGPA < amount) {
            return "Error: Insufficient GPA points for transfer.";
        }
        
        studentRepository.updateGPA(senderId, senderGPA - amount);
        studentRepository.updateGPA(receiverId, receiverGPA + amount);
        
        System.out.println("Transferred " + amount + " GPA points from student " + senderId + " to student " + receiverId + " at " + LocalDateTime.now());
        
        return "Success: GPA points transferred.";
    }
}