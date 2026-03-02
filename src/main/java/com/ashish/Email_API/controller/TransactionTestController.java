package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RestController
@RequestMapping("/api/transaction")
public class TransactionTestController {
  
  @Autowired
  private NumbertRepository numbertRepository;

  @PostMapping("/transaction_test")
  public ResponseEntity<List<Integer>> transactionTest() {
    if (!numbertRepository.exists()) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Table numbert does not exist");
    }
    List<Integer> results = new ArrayList<>();
    for (int currentInteger = 0; currentInteger <= 5; currentInteger++) {
      try {
        numbertRepository.insert(currentInteger);
        if (currentInteger % 2 == 0) {
          numbertRepository.commit();
        } else {
          numbertRepository.rollback();
        }
      } catch (Exception e) {
        numbertRepository.rollback();
      }
    }
    results = numbertRepository.findAll();
    return ResponseEntity.ok(results);
  }
}