package com.placementprep.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class AttemptResponseDTO {

    private Long id;
    private String userName;
    private String questionTitle;
    private String topicName;
    private boolean isCorrect;
    private LocalDateTime attemptedAt;
}