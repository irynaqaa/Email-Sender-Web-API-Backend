package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/swap")
public class IntegerSwapController {
    private static final Logger logger = LoggerFactory.getLogger(IntegerSwapController.class);

    @Autowired
    private IntegerSwapService integerSwapService;

    @PostMapping
    public ResponseEntity<Void> swap(@RequestBody IntegerSwapRequest request) {
        logger.info("Before Swap: first_value = {}, second_value = {}", request.getFirstValue(), request.getSecondValue());
        integerSwapService.swap(request.getFirstValue(), request.getSecondValue());
        logger.info("After Swap: first_value = {}, second_value = {}", request.getFirstValue(), request.getSecondValue());
        return ResponseEntity.ok().build();
    }
}