package com.ashish.Email_API.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionService {
    @Autowired
    private NumbertRepository numbertRepository;

    @Transactional
    public void insertInteger(int currentInteger) {
        numbertRepository.save(new Numbert(currentInteger));
        if (currentInteger % 2 != 0) {
            throw new RuntimeException("Odd number, rolling back");
        }
    }

    @Transactional
    public void processTransaction(int currentInteger) {
        try {
            numbertRepository.save(new Numbert(currentInteger));
            if (currentInteger % 2 != 0) {
                throw new RuntimeException("Odd number, rolling back");
            }
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            throw e;
        }
    }

    public List<Integer> getAllNumbers() {
        return numbertRepository.findAll().stream().map(Numbert::getValue).collect(Collectors.toList());
    }

    public List<Numbert> getAllRecords() {
        return numbertRepository.findAll();
    }
}