package com.nhsbsa.scenariogenerator.model;

import lombok.Data;
import jakarta.validation.constraints.NotNull;

@Data
public class ScenarioRequestDTO {

    @NotNull(message = "Technology is required")
    private String technology;

    @NotNull(message = "Role is required")
    private String role;

    @NotNull(message = "Environment is required")
    private String environment;
}
