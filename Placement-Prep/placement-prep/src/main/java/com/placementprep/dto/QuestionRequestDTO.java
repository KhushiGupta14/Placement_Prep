package com.placementprep.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class QuestionRequestDTO {

    @NotBlank(message = "Question title is required")
    private String title;

    @NotNull(message = "Topic ID is required")
    private Long topicId;
}