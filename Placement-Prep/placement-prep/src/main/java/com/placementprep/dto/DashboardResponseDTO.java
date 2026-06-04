package com.placementprep.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DashboardResponseDTO {

    private int totalAttempts;
    private double accuracy;
    private String weakestTopic;
}