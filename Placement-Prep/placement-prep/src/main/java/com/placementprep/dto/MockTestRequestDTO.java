package com.placementprep.dto;

import lombok.Data;

import java.util.Map;

@Data
public class MockTestRequestDTO {

    private Long userId;

    // questionId -> isCorrect (true/false)
    private Map<Long, Boolean> answers;
}