package com.placementprep.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TopicRequestDTO {

    @NotBlank(message = "Topic name is required")
    private String name;
}