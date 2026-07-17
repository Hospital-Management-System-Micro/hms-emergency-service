package com.enterprise.hms.emergency.service.controller;

import com.enterprise.hms.emergency.service.dto.EmergencyQueueDto;
import com.enterprise.hms.emergency.service.service.EmergencyQueueService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/emergencyqueues")
@RequiredArgsConstructor
public class EmergencyQueueController {

    private final EmergencyQueueService service;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'SYSTEM')")
    public ResponseEntity<Void> create(@Valid @RequestBody EmergencyQueueDto request) {
        // Logic implemented here
        return ResponseEntity.ok().build();
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('SCOPE_read')")
    public ResponseEntity<Void> getAll() {
        return ResponseEntity.ok().build();
    }
}
