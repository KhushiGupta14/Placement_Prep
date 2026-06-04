package com.placementprep.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MockTestResponseDTO {

    private int totalQuestions;
    private int correctAnswers;
    private double score;
}