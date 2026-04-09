package com.surya.portfolio.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.surya.portfolio.dto.ApiResponse;
import com.surya.portfolio.dto.MessageRequest;
import com.surya.portfolio.service.ContactService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class ContactController {

    private final ContactService contactService;

    @PostMapping
    public ResponseEntity<ApiResponse> send(@Valid @RequestBody MessageRequest req) {
        contactService.saveAndSend(req);
        return ResponseEntity.ok(new ApiResponse(true, "Message sent!"));
    }
}
