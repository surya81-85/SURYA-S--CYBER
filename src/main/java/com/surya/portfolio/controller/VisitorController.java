package com.surya.portfolio.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.surya.portfolio.service.VisitorService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/visitors")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class VisitorController {

    private final VisitorService visitorService;
    
    @GetMapping
    public ResponseEntity<?> getCount() {
    long count = visitorService.trackAndGet();  
    return ResponseEntity.ok(Map.of("count", count));
}
        @PostMapping
        public ResponseEntity<?> track() {
        long count = visitorService.trackAndGet();
        return ResponseEntity.ok(Map.of("count", count));
    }
}