package com.placementprep.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AttemptRequestDTO {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Question ID is required")
    private Long questionId;

    @NotNull(message = "Result is required")
    private Boolean isCorrect;
}