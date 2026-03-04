package com.ashish.Email_API.controller;

import com.ashish.Email_API.service.SwapService;
import com.ashish.Email_API.model.IntegerSwap;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
public class SwapController {

    private final SwapService swapService;

    @Autowired
    public SwapController(SwapService swapService) {
        this.swapService = swapService;
    }

    @PostMapping("/swap")
    public ResponseEntity<Void> swap(@RequestBody IntegerSwap swapRequest) {
        if (swapRequest.getFirstValue() == null || swapRequest.getSecondValue() == null) {
            return ResponseEntity.badRequest().build();
        }
        try {
            swapService.swapValues(swapRequest);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}