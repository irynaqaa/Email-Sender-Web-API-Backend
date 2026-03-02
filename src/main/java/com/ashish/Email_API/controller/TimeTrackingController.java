package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TimeTrackingController {
    @Autowired
    private TimeTrackingService timeTrackingService;

    @GetMapping("/time-tracking")
    public ResponseEntity<TimeLog> trackTime() throws InterruptedException {
        long initial_time, final_time, elapsed_time;

        initial_time = System.currentTimeMillis();
        System.out.println("Initial Time: " + initial_time);

        Thread.sleep(10000);

        final_time = System.currentTimeMillis();
        System.out.println("Final Time: " + final_time);

        elapsed_time = final_time - initial_time;
        System.out.println("Elapsed Time: " + elapsed_time);

        TimeLog timeLog = new TimeLog(initial_time, final_time, elapsed_time);
        
        return ResponseEntity.ok(timeLog);
    }
}