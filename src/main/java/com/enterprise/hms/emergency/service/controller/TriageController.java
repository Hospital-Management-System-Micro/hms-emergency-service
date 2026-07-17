package com.enterprise.hms.emergency.service.controller;

import com.enterprise.hms.emergency.service.dto.TriageDto;
import com.enterprise.hms.emergency.service.service.TriageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/triages")
@RequiredArgsConstructor
public class TriageController {

    private final TriageService service;

    @PostMapping
    public ResponseEntity<Void> create(@Valid @RequestBody TriageDto request) {
        // Stub: convert DTO to Entity and call service
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Void> getAll() {
        // Stub: call service and return mapped DTOs
        return ResponseEntity.ok().build();
    }
}
