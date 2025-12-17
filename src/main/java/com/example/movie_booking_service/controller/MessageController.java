package com.example.movie_booking_service.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping("api/welcome")
public class MessageController {

    @GetMapping("/msg")
    public ResponseEntity<String> welcomeMsg(){
        return ResponseEntity.ok("Hello World");
    }
}
