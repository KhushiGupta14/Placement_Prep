package com.placementprep.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.placementprep.dto.QuestionRequestDTO;
import com.placementprep.dto.QuestionResponseDTO;
import com.placementprep.service.QuestionService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/questions")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionService questionService;

    @PostMapping
    public ResponseEntity<QuestionResponseDTO> addQuestion(
            @Valid @RequestBody QuestionRequestDTO request) {

        return ResponseEntity.ok(questionService.addQuestion(request));
    }

    @GetMapping
    public ResponseEntity<List<QuestionResponseDTO>> getAllQuestions() {
        return ResponseEntity.ok(questionService.getAllQuestions());
    }
}