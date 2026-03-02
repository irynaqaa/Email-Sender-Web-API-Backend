package com.ashish.Email_API.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class TransactionTestService {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Transactional
    public List<Integer> processTransactions() {
        List<Integer> insertedNumbers = new ArrayList<>();
        if (!tableExists("numbert")) {
            throw new RuntimeException("Table numbert does not exist");
        }
        for (int currentInteger = 0; currentInteger <= 5; currentInteger++) {
            try {
                jdbcTemplate.update("INSERT INTO numbert (number) VALUES (?)", currentInteger);
                if (currentInteger % 2 == 0) {
                    insertedNumbers.add(currentInteger);
                } else {
                    throw new RuntimeException("Odd integer, rolling back");
                }
            } catch (Exception e) {
                throw new RuntimeException("Transaction failed, rolling back", e);
            }
        }
        return insertedNumbers;
    }

    private boolean tableExists(String tableName) {
        return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM information_schema.tables WHERE table_name = ?", new Object[]{tableName}, Integer.class) > 0;
    }
}