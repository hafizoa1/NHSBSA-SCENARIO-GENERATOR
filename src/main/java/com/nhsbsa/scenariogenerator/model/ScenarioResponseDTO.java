package com.nhsbsa.scenariogenerator.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ScenarioResponseDTO {

    public ScenarioResponseDTO(ScenarioRequestDTO scenarioRequestDTO) {
        this.technology = scenarioRequestDTO.getTechnology();
        this.role = scenarioRequestDTO.getRole();
        this.environment = scenarioRequestDTO.getEnvironment();
    }

    private String technology;

    private String role;

    private String environment;

    private Scenario scenario;
}
