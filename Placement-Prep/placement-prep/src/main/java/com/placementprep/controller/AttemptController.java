package com.placementprep.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.placementprep.dto.AttemptRequestDTO;
import com.placementprep.dto.AttemptResponseDTO;
import com.placementprep.dto.DashboardResponseDTO;
import com.placementprep.service.AttemptService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/attempts")
@RequiredArgsConstructor
public class AttemptController {

    private final AttemptService attemptService;

    @PostMapping
    public ResponseEntity<AttemptResponseDTO> addAttempt(
            @Valid @RequestBody AttemptRequestDTO request) {

        return ResponseEntity.ok(attemptService.addAttempt(request));
    }
    
    @GetMapping("/dashboard/{userId}")
    public ResponseEntity<DashboardResponseDTO> getDashboard(@PathVariable Long userId) {
        return ResponseEntity.ok(attemptService.getDashboard(userId));
    }
}