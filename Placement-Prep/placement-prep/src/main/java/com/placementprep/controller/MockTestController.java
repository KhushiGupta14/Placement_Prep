package com.placementprep.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.placementprep.dto.MockTestRequestDTO;
import com.placementprep.dto.MockTestResponseDTO;
import com.placementprep.service.MockTestService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/mock-test")
@RequiredArgsConstructor
public class MockTestController {

    private final MockTestService mockTestService;

    @PostMapping("/submit")
    public ResponseEntity<MockTestResponseDTO> submitTest(
            @Valid @RequestBody MockTestRequestDTO request) {

        return ResponseEntity.ok(mockTestService.submitTest(request));
    }
}