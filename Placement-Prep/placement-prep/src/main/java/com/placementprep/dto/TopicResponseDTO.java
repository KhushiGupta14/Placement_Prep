package com.placementprep.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TopicResponseDTO {
    private Long id;
    private String name;
}